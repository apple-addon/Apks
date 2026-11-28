.class public Lcom/sun/jersey/core/util/KeyComparatorHashMap;
.super Ljava/util/AbstractMap;
.source "SourceFile"

# interfaces
.implements Ljava/util/Map;
.implements Ljava/lang/Cloneable;
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/sun/jersey/core/util/KeyComparatorHashMap$EntrySet;,
        Lcom/sun/jersey/core/util/KeyComparatorHashMap$EntryIterator;,
        Lcom/sun/jersey/core/util/KeyComparatorHashMap$KeyIterator;,
        Lcom/sun/jersey/core/util/KeyComparatorHashMap$ValueIterator;,
        Lcom/sun/jersey/core/util/KeyComparatorHashMap$HashIterator;,
        Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<K:",
        "Ljava/lang/Object;",
        "V:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/util/AbstractMap<",
        "TK;TV;>;",
        "Ljava/util/Map<",
        "TK;TV;>;",
        "Ljava/lang/Cloneable;",
        "Ljava/io/Serializable;"
    }
.end annotation


# static fields
.field static final DEFAULT_INITIAL_CAPACITY:I = 0x10

.field static final DEFAULT_LOAD_FACTOR:F = 0.75f

.field static final MAXIMUM_CAPACITY:I = 0x40000000

.field static final NULL_KEY:Ljava/lang/Object;


# instance fields
.field private transient entrySet:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/util/Map$Entry<",
            "TK;TV;>;>;"
        }
    .end annotation
.end field

.field final keyComparator:Lcom/sun/jersey/core/util/KeyComparator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/sun/jersey/core/util/KeyComparator<",
            "TK;>;"
        }
    .end annotation
.end field

.field final loadFactor:F

.field volatile transient modCount:I

.field transient size:I

.field transient table:[Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry<",
            "TK;TV;>;"
        }
    .end annotation
.end field

.field threshold:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->NULL_KEY:Ljava/lang/Object;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(IFLcom/sun/jersey/core/util/KeyComparator;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IF",
            "Lcom/sun/jersey/core/util/KeyComparator<",
            "TK;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/util/AbstractMap;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->entrySet:Ljava/util/Set;

    if-ltz p1, :cond_3

    const/high16 v0, 0x40000000    # 2.0f

    if-le p1, v0, :cond_0

    const/high16 p1, 0x40000000    # 2.0f

    :cond_0
    const/4 v0, 0x0

    cmpg-float v0, p2, v0

    if-lez v0, :cond_2

    .line 3
    invoke-static {p2}, Ljava/lang/Float;->isNaN(F)Z

    move-result v0

    if-nez v0, :cond_2

    const/4 v0, 0x1

    :goto_0
    if-ge v0, p1, :cond_1

    shl-int/lit8 v0, v0, 0x1

    goto :goto_0

    .line 4
    :cond_1
    iput p2, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->loadFactor:F

    int-to-float p1, v0

    mul-float p1, p1, p2

    float-to-int p1, p1

    .line 5
    iput p1, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->threshold:I

    .line 6
    new-array p1, v0, [Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    iput-object p1, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->table:[Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 7
    invoke-virtual {p0}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->init()V

    .line 8
    iput-object p3, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->keyComparator:Lcom/sun/jersey/core/util/KeyComparator;

    return-void

    .line 9
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p2

    invoke-static {p2}, Lcom/sun/jersey/impl/ImplMessages;->ILLEGAL_LOAD_FACTOR(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 10
    :cond_3
    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-static {p1}, Lcom/sun/jersey/impl/ImplMessages;->ILLEGAL_INITIAL_CAPACITY(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2
.end method

.method public constructor <init>(ILcom/sun/jersey/core/util/KeyComparator;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lcom/sun/jersey/core/util/KeyComparator<",
            "TK;>;)V"
        }
    .end annotation

    const/high16 v0, 0x3f400000    # 0.75f

    .line 11
    invoke-direct {p0, p1, v0, p2}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;-><init>(IFLcom/sun/jersey/core/util/KeyComparator;)V

    return-void
.end method

.method public constructor <init>(Lcom/sun/jersey/core/util/KeyComparator;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/sun/jersey/core/util/KeyComparator<",
            "TK;>;)V"
        }
    .end annotation

    .line 12
    invoke-direct {p0}, Ljava/util/AbstractMap;-><init>()V

    const/4 v0, 0x0

    .line 13
    iput-object v0, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->entrySet:Ljava/util/Set;

    const/high16 v0, 0x3f400000    # 0.75f

    .line 14
    iput v0, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->loadFactor:F

    const/16 v0, 0xc

    .line 15
    iput v0, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->threshold:I

    const/16 v0, 0x10

    .line 16
    new-array v0, v0, [Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    iput-object v0, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->table:[Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 17
    invoke-virtual {p0}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->init()V

    .line 18
    iput-object p1, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->keyComparator:Lcom/sun/jersey/core/util/KeyComparator;

    return-void
.end method

.method public constructor <init>(Ljava/util/Map;Lcom/sun/jersey/core/util/KeyComparator;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "+TK;+TV;>;",
            "Lcom/sun/jersey/core/util/KeyComparator<",
            "TK;>;)V"
        }
    .end annotation

    .line 19
    invoke-interface {p1}, Ljava/util/Map;->size()I

    move-result v0

    int-to-float v0, v0

    const/high16 v1, 0x3f400000    # 0.75f

    div-float/2addr v0, v1

    float-to-int v0, v0

    add-int/lit8 v0, v0, 0x1

    const/16 v2, 0x10

    invoke-static {v0, v2}, Ljava/lang/Math;->max(II)I

    move-result v0

    invoke-direct {p0, v0, v1, p2}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;-><init>(IFLcom/sun/jersey/core/util/KeyComparator;)V

    .line 20
    invoke-virtual {p0, p1}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->putAllForCreate(Ljava/util/Map;)V

    return-void
.end method

.method private containsNullValue()Z
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->table:[Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x0

    .line 5
    :goto_0
    array-length v3, v0

    .line 6
    if-ge v2, v3, :cond_2

    .line 7
    .line 8
    aget-object v3, v0, v2

    .line 9
    .line 10
    :goto_1
    if-eqz v3, :cond_1

    .line 11
    .line 12
    iget-object v4, v3, Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;->value:Ljava/lang/Object;

    .line 13
    .line 14
    if-nez v4, :cond_0

    .line 15
    .line 16
    const/4 v0, 0x1

    .line 17
    return v0

    .line 18
    :cond_0
    iget-object v3, v3, Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;->next:Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_2
    return v1
.end method

.method public static eq(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 0

    .line 1
    if-eq p0, p1, :cond_1

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    goto :goto_1

    .line 12
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 13
    :goto_1
    return p0
.end method

.method public static hash(Ljava/lang/Object;)I
    .locals 1

    .line 2
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    move-result p0

    shl-int/lit8 v0, p0, 0x9

    not-int v0, v0

    add-int/2addr p0, v0

    ushr-int/lit8 v0, p0, 0xe

    xor-int/2addr p0, v0

    shl-int/lit8 v0, p0, 0x4

    add-int/2addr p0, v0

    ushr-int/lit8 v0, p0, 0xa

    xor-int/2addr p0, v0

    return p0
.end method

.method public static indexFor(II)I
    .locals 0

    add-int/lit8 p1, p1, -0x1

    and-int/2addr p0, p1

    return p0
.end method

.method public static isNull(Ljava/lang/Object;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;)Z"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->NULL_KEY:Ljava/lang/Object;

    .line 2
    .line 3
    if-ne p0, v0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 p0, 0x0

    .line 8
    :goto_0
    return p0
.end method

.method public static maskNull(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;)TT;"
        }
    .end annotation

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    sget-object p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->NULL_KEY:Ljava/lang/Object;

    .line 4
    .line 5
    :cond_0
    return-object p0
.end method

.method private putForCreate(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;TV;)V"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->maskNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->keyComparatorHash(Ljava/lang/Object;)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iget-object v1, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->table:[Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 10
    .line 11
    array-length v1, v1

    .line 12
    invoke-static {v0, v1}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->indexFor(II)I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    iget-object v2, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->table:[Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 17
    .line 18
    aget-object v2, v2, v1

    .line 19
    .line 20
    :goto_0
    if-eqz v2, :cond_1

    .line 21
    .line 22
    iget v3, v2, Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;->hash:I

    .line 23
    .line 24
    if-ne v3, v0, :cond_0

    .line 25
    .line 26
    iget-object v3, v2, Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;->key:Ljava/lang/Object;

    .line 27
    .line 28
    invoke-virtual {p0, p1, v3}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->keyComparatorEq(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    if-eqz v3, :cond_0

    .line 33
    .line 34
    iput-object p2, v2, Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;->value:Ljava/lang/Object;

    .line 35
    .line 36
    return-void

    .line 37
    :cond_0
    iget-object v2, v2, Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;->next:Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    invoke-virtual {p0, v0, p1, p2, v1}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->createEntry(ILjava/lang/Object;Ljava/lang/Object;I)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method private readObject(Ljava/io/ObjectInputStream;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljava/lang/ClassNotFoundException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/io/ObjectInputStream;->defaultReadObject()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/io/ObjectInputStream;->readInt()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    new-array v0, v0, [Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->table:[Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->init()V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1}, Ljava/io/ObjectInputStream;->readInt()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    const/4 v1, 0x0

    .line 20
    :goto_0
    if-ge v1, v0, :cond_0

    .line 21
    .line 22
    invoke-virtual {p1}, Ljava/io/ObjectInputStream;->readObject()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-virtual {p1}, Ljava/io/ObjectInputStream;->readObject()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    invoke-direct {p0, v2, v3}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->putForCreate(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    add-int/lit8 v1, v1, 0x1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    return-void
.end method

.method public static unmaskNull(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;)TT;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->NULL_KEY:Ljava/lang/Object;

    .line 2
    .line 3
    if-ne p0, v0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    :cond_0
    return-object p0
.end method

.method private writeObject(Ljava/io/ObjectOutputStream;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->entrySet()Ljava/util/Set;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p1}, Ljava/io/ObjectOutputStream;->defaultWriteObject()V

    .line 10
    .line 11
    .line 12
    iget-object v1, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->table:[Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 13
    .line 14
    array-length v1, v1

    .line 15
    invoke-virtual {p1, v1}, Ljava/io/ObjectOutputStream;->writeInt(I)V

    .line 16
    .line 17
    .line 18
    iget v1, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->size:I

    .line 19
    .line 20
    invoke-virtual {p1, v1}, Ljava/io/ObjectOutputStream;->writeInt(I)V

    .line 21
    .line 22
    .line 23
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    check-cast v1, Ljava/util/Map$Entry;

    .line 34
    .line 35
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-virtual {p1, v2}, Ljava/io/ObjectOutputStream;->writeObject(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-virtual {p1, v1}, Ljava/io/ObjectOutputStream;->writeObject(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_0
    return-void
.end method


# virtual methods
.method public addEntry(ILjava/lang/Object;Ljava/lang/Object;I)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ITK;TV;I)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->table:[Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 2
    .line 3
    aget-object v1, v0, p4

    .line 4
    .line 5
    new-instance v2, Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 6
    .line 7
    invoke-direct {v2, p1, p2, p3, v1}, Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;-><init>(ILjava/lang/Object;Ljava/lang/Object;Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;)V

    .line 8
    .line 9
    .line 10
    aput-object v2, v0, p4

    .line 11
    .line 12
    iget p1, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->size:I

    .line 13
    .line 14
    add-int/lit8 p2, p1, 0x1

    .line 15
    .line 16
    iput p2, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->size:I

    .line 17
    .line 18
    iget p2, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->threshold:I

    .line 19
    .line 20
    if-lt p1, p2, :cond_0

    .line 21
    .line 22
    iget-object p1, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->table:[Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 23
    .line 24
    array-length p1, p1

    .line 25
    mul-int/lit8 p1, p1, 0x2

    .line 26
    .line 27
    invoke-virtual {p0, p1}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->resize(I)V

    .line 28
    .line 29
    .line 30
    :cond_0
    return-void
.end method

.method public capacity()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->table:[Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 2
    .line 3
    array-length v0, v0

    .line 4
    return v0
.end method

.method public clear()V
    .locals 4

    .line 1
    iget v0, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->modCount:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    iput v0, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->modCount:I

    .line 6
    .line 7
    iget-object v0, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->table:[Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    const/4 v2, 0x0

    .line 11
    :goto_0
    array-length v3, v0

    .line 12
    if-ge v2, v3, :cond_0

    .line 13
    .line 14
    const/4 v3, 0x0

    .line 15
    aput-object v3, v0, v2

    .line 16
    .line 17
    add-int/lit8 v2, v2, 0x1

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iput v1, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->size:I

    .line 21
    .line 22
    return-void
.end method

.method public clone()Ljava/lang/Object;
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    invoke-super {p0}, Ljava/util/AbstractMap;->clone()Ljava/lang/Object;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    check-cast v1, Lcom/sun/jersey/core/util/KeyComparatorHashMap;
    :try_end_0
    .catch Ljava/lang/CloneNotSupportedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :catch_0
    move-object v1, v0

    .line 10
    :goto_0
    iget-object v2, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->table:[Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 11
    .line 12
    array-length v2, v2

    .line 13
    new-array v2, v2, [Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 14
    .line 15
    iput-object v2, v1, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->table:[Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 16
    .line 17
    iput-object v0, v1, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->entrySet:Ljava/util/Set;

    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    iput v0, v1, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->modCount:I

    .line 21
    .line 22
    iput v0, v1, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->size:I

    .line 23
    .line 24
    invoke-virtual {v1}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->init()V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v1, p0}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->putAllForCreate(Ljava/util/Map;)V

    .line 28
    .line 29
    .line 30
    return-object v1
.end method

.method public containsKey(Ljava/lang/Object;)Z
    .locals 3

    .line 1
    invoke-static {p1}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->maskNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->keyComparatorHash(Ljava/lang/Object;)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iget-object v1, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->table:[Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 10
    .line 11
    array-length v1, v1

    .line 12
    invoke-static {v0, v1}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->indexFor(II)I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    iget-object v2, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->table:[Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 17
    .line 18
    aget-object v1, v2, v1

    .line 19
    .line 20
    :goto_0
    if-eqz v1, :cond_1

    .line 21
    .line 22
    iget v2, v1, Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;->hash:I

    .line 23
    .line 24
    if-ne v2, v0, :cond_0

    .line 25
    .line 26
    iget-object v2, v1, Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;->key:Ljava/lang/Object;

    .line 27
    .line 28
    invoke-virtual {p0, p1, v2}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->keyComparatorEq(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    if-eqz v2, :cond_0

    .line 33
    .line 34
    const/4 p1, 0x1

    .line 35
    return p1

    .line 36
    :cond_0
    iget-object v1, v1, Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;->next:Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    const/4 p1, 0x0

    .line 40
    return p1
.end method

.method public containsValue(Ljava/lang/Object;)Z
    .locals 5

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->containsNullValue()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->table:[Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    const/4 v2, 0x0

    .line 12
    :goto_0
    array-length v3, v0

    .line 13
    if-ge v2, v3, :cond_3

    .line 14
    .line 15
    aget-object v3, v0, v2

    .line 16
    .line 17
    :goto_1
    if-eqz v3, :cond_2

    .line 18
    .line 19
    iget-object v4, v3, Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;->value:Ljava/lang/Object;

    .line 20
    .line 21
    invoke-virtual {p1, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v4

    .line 25
    if-eqz v4, :cond_1

    .line 26
    .line 27
    const/4 p1, 0x1

    .line 28
    return p1

    .line 29
    :cond_1
    iget-object v3, v3, Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;->next:Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_2
    add-int/lit8 v2, v2, 0x1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_3
    return v1
.end method

.method public createEntry(ILjava/lang/Object;Ljava/lang/Object;I)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ITK;TV;I)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->table:[Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 2
    .line 3
    aget-object v1, v0, p4

    .line 4
    .line 5
    new-instance v2, Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 6
    .line 7
    invoke-direct {v2, p1, p2, p3, v1}, Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;-><init>(ILjava/lang/Object;Ljava/lang/Object;Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;)V

    .line 8
    .line 9
    .line 10
    aput-object v2, v0, p4

    .line 11
    .line 12
    iget p1, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->size:I

    .line 13
    .line 14
    add-int/lit8 p1, p1, 0x1

    .line 15
    .line 16
    iput p1, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->size:I

    .line 17
    .line 18
    return-void
.end method

.method public entrySet()Ljava/util/Set;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/util/Map$Entry<",
            "TK;TV;>;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->entrySet:Ljava/util/Set;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    new-instance v0, Lcom/sun/jersey/core/util/KeyComparatorHashMap$EntrySet;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, p0, v1}, Lcom/sun/jersey/core/util/KeyComparatorHashMap$EntrySet;-><init>(Lcom/sun/jersey/core/util/KeyComparatorHashMap;Lcom/sun/jersey/core/util/KeyComparatorHashMap$1;)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->entrySet:Ljava/util/Set;

    .line 13
    .line 14
    :goto_0
    return-object v0
.end method

.method public get(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")TV;"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->maskNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->keyComparatorHash(Ljava/lang/Object;)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iget-object v1, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->table:[Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 10
    .line 11
    array-length v1, v1

    .line 12
    invoke-static {v0, v1}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->indexFor(II)I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    iget-object v2, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->table:[Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 17
    .line 18
    aget-object v1, v2, v1

    .line 19
    .line 20
    :goto_0
    if-nez v1, :cond_0

    .line 21
    .line 22
    const/4 p1, 0x0

    .line 23
    return-object p1

    .line 24
    :cond_0
    iget v2, v1, Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;->hash:I

    .line 25
    .line 26
    if-ne v2, v0, :cond_1

    .line 27
    .line 28
    iget-object v2, v1, Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;->key:Ljava/lang/Object;

    .line 29
    .line 30
    invoke-virtual {p0, p1, v2}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->keyComparatorEq(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-eqz v2, :cond_1

    .line 35
    .line 36
    iget-object p1, v1, Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;->value:Ljava/lang/Object;

    .line 37
    .line 38
    return-object p1

    .line 39
    :cond_1
    iget-object v1, v1, Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;->next:Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 40
    .line 41
    goto :goto_0
.end method

.method public getDEFAULT_INITIAL_CAPACITY()I
    .locals 1

    const/16 v0, 0x10

    return v0
.end method

.method public getEntry(Ljava/lang/Object;)Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;)",
            "Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry<",
            "TK;TV;>;"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->maskNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->keyComparatorHash(Ljava/lang/Object;)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iget-object v1, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->table:[Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 10
    .line 11
    array-length v1, v1

    .line 12
    invoke-static {v0, v1}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->indexFor(II)I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    iget-object v2, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->table:[Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 17
    .line 18
    aget-object v1, v2, v1

    .line 19
    .line 20
    :goto_0
    if-eqz v1, :cond_1

    .line 21
    .line 22
    iget v2, v1, Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;->hash:I

    .line 23
    .line 24
    if-ne v2, v0, :cond_0

    .line 25
    .line 26
    iget-object v2, v1, Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;->key:Ljava/lang/Object;

    .line 27
    .line 28
    invoke-virtual {p0, p1, v2}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->keyComparatorEq(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    if-nez v2, :cond_1

    .line 33
    .line 34
    :cond_0
    iget-object v1, v1, Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;->next:Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    return-object v1
.end method

.method public getModCount()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->modCount:I

    .line 2
    .line 3
    return v0
.end method

.method public hash(I)I
    .locals 1

    .line 1
    shl-int/lit8 v0, p1, 0x9

    not-int v0, v0

    add-int/2addr p1, v0

    ushr-int/lit8 v0, p1, 0xe

    xor-int/2addr p1, v0

    shl-int/lit8 v0, p1, 0x4

    add-int/2addr p1, v0

    ushr-int/lit8 v0, p1, 0xa

    xor-int/2addr p1, v0

    return p1
.end method

.method public init()V
    .locals 0

    return-void
.end method

.method public isEmpty()Z
    .locals 1

    .line 1
    iget v0, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->size:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    return v0
.end method

.method public keyComparatorEq(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;TK;)Z"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->isNull(Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x1

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    if-ne p1, p2, :cond_0

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    :cond_0
    return v1

    .line 13
    :cond_1
    invoke-static {p2}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->isNull(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_3

    .line 18
    .line 19
    if-ne p1, p2, :cond_2

    .line 20
    .line 21
    const/4 v1, 0x1

    .line 22
    :cond_2
    return v1

    .line 23
    :cond_3
    if-eq p1, p2, :cond_4

    .line 24
    .line 25
    iget-object v0, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->keyComparator:Lcom/sun/jersey/core/util/KeyComparator;

    .line 26
    .line 27
    invoke-interface {v0, p1, p2}, Lcom/sun/jersey/core/util/KeyComparator;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    if-eqz p1, :cond_5

    .line 32
    .line 33
    :cond_4
    const/4 v1, 0x1

    .line 34
    :cond_5
    return v1
.end method

.method public keyComparatorHash(Ljava/lang/Object;)I
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;)I"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->isNull(Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    :goto_0
    invoke-virtual {p0, p1}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->hash(I)I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    goto :goto_1

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->keyComparator:Lcom/sun/jersey/core/util/KeyComparator;

    .line 17
    .line 18
    invoke-interface {v0, p1}, Lcom/sun/jersey/core/util/KeyComparator;->hash(Ljava/lang/Object;)I

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    goto :goto_0

    .line 23
    :goto_1
    return p1
.end method

.method public loadFactor()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->loadFactor:F

    .line 2
    .line 3
    return v0
.end method

.method public newEntryIterator()Ljava/util/Iterator;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "Ljava/util/Map$Entry<",
            "TK;TV;>;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/sun/jersey/core/util/KeyComparatorHashMap$EntryIterator;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lcom/sun/jersey/core/util/KeyComparatorHashMap$EntryIterator;-><init>(Lcom/sun/jersey/core/util/KeyComparatorHashMap;Lcom/sun/jersey/core/util/KeyComparatorHashMap$1;)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method

.method public newKeyIterator()Ljava/util/Iterator;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "TK;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/sun/jersey/core/util/KeyComparatorHashMap$KeyIterator;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lcom/sun/jersey/core/util/KeyComparatorHashMap$KeyIterator;-><init>(Lcom/sun/jersey/core/util/KeyComparatorHashMap;Lcom/sun/jersey/core/util/KeyComparatorHashMap$1;)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method

.method public newValueIterator()Ljava/util/Iterator;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "TV;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/sun/jersey/core/util/KeyComparatorHashMap$ValueIterator;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lcom/sun/jersey/core/util/KeyComparatorHashMap$ValueIterator;-><init>(Lcom/sun/jersey/core/util/KeyComparatorHashMap;Lcom/sun/jersey/core/util/KeyComparatorHashMap$1;)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method

.method public put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;TV;)TV;"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->maskNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->keyComparatorHash(Ljava/lang/Object;)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iget-object v1, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->table:[Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 10
    .line 11
    array-length v1, v1

    .line 12
    invoke-static {v0, v1}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->indexFor(II)I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    iget-object v2, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->table:[Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 17
    .line 18
    aget-object v2, v2, v1

    .line 19
    .line 20
    :goto_0
    if-eqz v2, :cond_1

    .line 21
    .line 22
    iget v3, v2, Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;->hash:I

    .line 23
    .line 24
    if-ne v3, v0, :cond_0

    .line 25
    .line 26
    iget-object v3, v2, Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;->key:Ljava/lang/Object;

    .line 27
    .line 28
    invoke-virtual {p0, p1, v3}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->keyComparatorEq(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    if-eqz v3, :cond_0

    .line 33
    .line 34
    iget-object p1, v2, Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;->value:Ljava/lang/Object;

    .line 35
    .line 36
    iput-object p2, v2, Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;->value:Ljava/lang/Object;

    .line 37
    .line 38
    invoke-virtual {v2, p0}, Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;->recordAccess(Lcom/sun/jersey/core/util/KeyComparatorHashMap;)V

    .line 39
    .line 40
    .line 41
    return-object p1

    .line 42
    :cond_0
    iget-object v2, v2, Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;->next:Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    iget v2, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->modCount:I

    .line 46
    .line 47
    add-int/lit8 v2, v2, 0x1

    .line 48
    .line 49
    iput v2, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->modCount:I

    .line 50
    .line 51
    invoke-virtual {p0, v0, p1, p2, v1}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->addEntry(ILjava/lang/Object;Ljava/lang/Object;I)V

    .line 52
    .line 53
    .line 54
    const/4 p1, 0x0

    .line 55
    return-object p1
.end method

.method public putAll(Ljava/util/Map;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "+TK;+TV;>;)V"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/util/Map;->size()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget v1, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->threshold:I

    .line 9
    .line 10
    if-le v0, v1, :cond_3

    .line 11
    .line 12
    int-to-float v0, v0

    .line 13
    iget v1, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->loadFactor:F

    .line 14
    .line 15
    div-float/2addr v0, v1

    .line 16
    const/high16 v1, 0x3f800000    # 1.0f

    .line 17
    .line 18
    add-float/2addr v0, v1

    .line 19
    float-to-int v0, v0

    .line 20
    const/high16 v1, 0x40000000    # 2.0f

    .line 21
    .line 22
    if-le v0, v1, :cond_1

    .line 23
    .line 24
    const/high16 v0, 0x40000000    # 2.0f

    .line 25
    .line 26
    :cond_1
    iget-object v1, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->table:[Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 27
    .line 28
    array-length v1, v1

    .line 29
    :goto_0
    if-ge v1, v0, :cond_2

    .line 30
    .line 31
    shl-int/lit8 v1, v1, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_2
    iget-object v0, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->table:[Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 35
    .line 36
    array-length v0, v0

    .line 37
    if-le v1, v0, :cond_3

    .line 38
    .line 39
    invoke-virtual {p0, v1}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->resize(I)V

    .line 40
    .line 41
    .line 42
    :cond_3
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    if-eqz v0, :cond_4

    .line 55
    .line 56
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    check-cast v0, Ljava/util/Map$Entry;

    .line 61
    .line 62
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    invoke-virtual {p0, v1, v0}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_4
    return-void
.end method

.method public putAllForCreate(Ljava/util/Map;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "+TK;+TV;>;)V"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Ljava/util/Map$Entry;

    .line 20
    .line 21
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-direct {p0, v1, v0}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->putForCreate(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    return-void
.end method

.method public remove(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")TV;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->removeEntryForKey(Ljava/lang/Object;)Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iget-object p1, p1, Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;->value:Ljava/lang/Object;

    .line 10
    .line 11
    :goto_0
    return-object p1
.end method

.method public removeEntryForKey(Ljava/lang/Object;)Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")",
            "Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry<",
            "TK;TV;>;"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->maskNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->keyComparatorHash(Ljava/lang/Object;)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iget-object v1, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->table:[Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 10
    .line 11
    array-length v1, v1

    .line 12
    invoke-static {v0, v1}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->indexFor(II)I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    iget-object v2, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->table:[Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 17
    .line 18
    aget-object v2, v2, v1

    .line 19
    .line 20
    move-object v3, v2

    .line 21
    :goto_0
    if-eqz v2, :cond_2

    .line 22
    .line 23
    iget-object v4, v2, Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;->next:Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 24
    .line 25
    iget v5, v2, Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;->hash:I

    .line 26
    .line 27
    if-ne v5, v0, :cond_1

    .line 28
    .line 29
    iget-object v5, v2, Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;->key:Ljava/lang/Object;

    .line 30
    .line 31
    invoke-virtual {p0, p1, v5}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->keyComparatorEq(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v5

    .line 35
    if-eqz v5, :cond_1

    .line 36
    .line 37
    iget p1, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->modCount:I

    .line 38
    .line 39
    add-int/lit8 p1, p1, 0x1

    .line 40
    .line 41
    iput p1, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->modCount:I

    .line 42
    .line 43
    iget p1, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->size:I

    .line 44
    .line 45
    add-int/lit8 p1, p1, -0x1

    .line 46
    .line 47
    iput p1, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->size:I

    .line 48
    .line 49
    if-ne v3, v2, :cond_0

    .line 50
    .line 51
    iget-object p1, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->table:[Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 52
    .line 53
    aput-object v4, p1, v1

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_0
    iput-object v4, v3, Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;->next:Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 57
    .line 58
    :goto_1
    invoke-virtual {v2, p0}, Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;->recordRemoval(Lcom/sun/jersey/core/util/KeyComparatorHashMap;)V

    .line 59
    .line 60
    .line 61
    return-object v2

    .line 62
    :cond_1
    move-object v3, v2

    .line 63
    move-object v2, v4

    .line 64
    goto :goto_0

    .line 65
    :cond_2
    return-object v2
.end method

.method public removeMapping(Ljava/lang/Object;)Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")",
            "Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry<",
            "TK;TV;>;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Ljava/util/Map$Entry;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    return-object p1

    .line 7
    :cond_0
    check-cast p1, Ljava/util/Map$Entry;

    .line 8
    .line 9
    invoke-interface {p1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-static {v0}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->maskNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {p0, v0}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->keyComparatorHash(Ljava/lang/Object;)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    iget-object v1, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->table:[Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 22
    .line 23
    array-length v1, v1

    .line 24
    invoke-static {v0, v1}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->indexFor(II)I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    iget-object v2, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->table:[Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 29
    .line 30
    aget-object v2, v2, v1

    .line 31
    .line 32
    move-object v3, v2

    .line 33
    :goto_0
    if-eqz v2, :cond_3

    .line 34
    .line 35
    iget-object v4, v2, Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;->next:Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 36
    .line 37
    iget v5, v2, Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;->hash:I

    .line 38
    .line 39
    if-ne v5, v0, :cond_2

    .line 40
    .line 41
    invoke-virtual {v2, p1}, Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;->equals(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v5

    .line 45
    if-eqz v5, :cond_2

    .line 46
    .line 47
    iget p1, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->modCount:I

    .line 48
    .line 49
    add-int/lit8 p1, p1, 0x1

    .line 50
    .line 51
    iput p1, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->modCount:I

    .line 52
    .line 53
    iget p1, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->size:I

    .line 54
    .line 55
    add-int/lit8 p1, p1, -0x1

    .line 56
    .line 57
    iput p1, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->size:I

    .line 58
    .line 59
    if-ne v3, v2, :cond_1

    .line 60
    .line 61
    iget-object p1, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->table:[Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 62
    .line 63
    aput-object v4, p1, v1

    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_1
    iput-object v4, v3, Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;->next:Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 67
    .line 68
    :goto_1
    invoke-virtual {v2, p0}, Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;->recordRemoval(Lcom/sun/jersey/core/util/KeyComparatorHashMap;)V

    .line 69
    .line 70
    .line 71
    return-object v2

    .line 72
    :cond_2
    move-object v3, v2

    .line 73
    move-object v2, v4

    .line 74
    goto :goto_0

    .line 75
    :cond_3
    return-object v2
.end method

.method public resize(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->table:[Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 2
    .line 3
    array-length v0, v0

    .line 4
    const/high16 v1, 0x40000000    # 2.0f

    .line 5
    .line 6
    if-ne v0, v1, :cond_0

    .line 7
    .line 8
    const p1, 0x7fffffff

    .line 9
    .line 10
    .line 11
    iput p1, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->threshold:I

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    new-array v0, p1, [Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 15
    .line 16
    invoke-virtual {p0, v0}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->transfer([Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;)V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->table:[Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 20
    .line 21
    int-to-float p1, p1

    .line 22
    iget v0, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->loadFactor:F

    .line 23
    .line 24
    mul-float p1, p1, v0

    .line 25
    .line 26
    float-to-int p1, p1

    .line 27
    iput p1, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->threshold:I

    .line 28
    .line 29
    return-void
.end method

.method public size()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->size:I

    .line 2
    .line 3
    return v0
.end method

.method public transfer([Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry<",
            "TK;TV;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->table:[Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 2
    .line 3
    array-length v1, p1

    .line 4
    const/4 v2, 0x0

    .line 5
    :goto_0
    array-length v3, v0

    .line 6
    if-ge v2, v3, :cond_2

    .line 7
    .line 8
    aget-object v3, v0, v2

    .line 9
    .line 10
    if-eqz v3, :cond_1

    .line 11
    .line 12
    const/4 v4, 0x0

    .line 13
    aput-object v4, v0, v2

    .line 14
    .line 15
    :goto_1
    iget-object v4, v3, Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;->next:Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 16
    .line 17
    iget v5, v3, Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;->hash:I

    .line 18
    .line 19
    invoke-static {v5, v1}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->indexFor(II)I

    .line 20
    .line 21
    .line 22
    move-result v5

    .line 23
    aget-object v6, p1, v5

    .line 24
    .line 25
    iput-object v6, v3, Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;->next:Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 26
    .line 27
    aput-object v3, p1, v5

    .line 28
    .line 29
    if-nez v4, :cond_0

    .line 30
    .line 31
    goto :goto_2

    .line 32
    :cond_0
    move-object v3, v4

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    :goto_2
    add-int/lit8 v2, v2, 0x1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_2
    return-void
.end method
