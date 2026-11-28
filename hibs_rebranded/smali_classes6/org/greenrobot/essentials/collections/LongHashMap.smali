.class public Lorg/greenrobot/essentials/collections/LongHashMap;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lorg/greenrobot/essentials/collections/LongHashMap$Synchronized;,
        Lorg/greenrobot/essentials/collections/LongHashMap$Entry;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# static fields
.field protected static final DEFAULT_CAPACITY:I = 0x10


# instance fields
.field private capacity:I

.field private volatile size:I

.field private table:[Lorg/greenrobot/essentials/collections/LongHashMap$Entry;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lorg/greenrobot/essentials/collections/LongHashMap$Entry<",
            "TT;>;"
        }
    .end annotation
.end field

.field private threshold:I


# direct methods
.method public constructor <init>()V
    .locals 1

    const/16 v0, 0x10

    .line 1
    invoke-direct {p0, v0}, Lorg/greenrobot/essentials/collections/LongHashMap;-><init>(I)V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput p1, p0, Lorg/greenrobot/essentials/collections/LongHashMap;->capacity:I

    mul-int/lit8 v0, p1, 0x4

    .line 4
    div-int/lit8 v0, v0, 0x3

    iput v0, p0, Lorg/greenrobot/essentials/collections/LongHashMap;->threshold:I

    .line 5
    new-array p1, p1, [Lorg/greenrobot/essentials/collections/LongHashMap$Entry;

    iput-object p1, p0, Lorg/greenrobot/essentials/collections/LongHashMap;->table:[Lorg/greenrobot/essentials/collections/LongHashMap$Entry;

    return-void
.end method

.method public static createSynchronized()Lorg/greenrobot/essentials/collections/LongHashMap;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">()",
            "Lorg/greenrobot/essentials/collections/LongHashMap<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lorg/greenrobot/essentials/collections/LongHashMap$Synchronized;

    const/16 v1, 0x10

    invoke-direct {v0, v1}, Lorg/greenrobot/essentials/collections/LongHashMap$Synchronized;-><init>(I)V

    return-object v0
.end method

.method public static createSynchronized(I)Lorg/greenrobot/essentials/collections/LongHashMap;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(I)",
            "Lorg/greenrobot/essentials/collections/LongHashMap<",
            "TT;>;"
        }
    .end annotation

    .line 2
    new-instance v0, Lorg/greenrobot/essentials/collections/LongHashMap$Synchronized;

    invoke-direct {v0, p0}, Lorg/greenrobot/essentials/collections/LongHashMap$Synchronized;-><init>(I)V

    return-object v0
.end method


# virtual methods
.method public clear()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lorg/greenrobot/essentials/collections/LongHashMap;->size:I

    .line 3
    .line 4
    iget-object v0, p0, Lorg/greenrobot/essentials/collections/LongHashMap;->table:[Lorg/greenrobot/essentials/collections/LongHashMap$Entry;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-static {v0, v1}, Ljava/util/Arrays;->fill([Ljava/lang/Object;Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public containsKey(J)Z
    .locals 4

    .line 1
    const/16 v0, 0x20

    .line 2
    .line 3
    ushr-long v0, p1, v0

    .line 4
    .line 5
    long-to-int v1, v0

    .line 6
    long-to-int v0, p1

    .line 7
    xor-int/2addr v0, v1

    .line 8
    const v1, 0x7fffffff

    .line 9
    .line 10
    .line 11
    and-int/2addr v0, v1

    .line 12
    iget v1, p0, Lorg/greenrobot/essentials/collections/LongHashMap;->capacity:I

    .line 13
    .line 14
    rem-int/2addr v0, v1

    .line 15
    iget-object v1, p0, Lorg/greenrobot/essentials/collections/LongHashMap;->table:[Lorg/greenrobot/essentials/collections/LongHashMap$Entry;

    .line 16
    .line 17
    aget-object v0, v1, v0

    .line 18
    .line 19
    :goto_0
    if-eqz v0, :cond_1

    .line 20
    .line 21
    iget-wide v1, v0, Lorg/greenrobot/essentials/collections/LongHashMap$Entry;->key:J

    .line 22
    .line 23
    cmp-long v3, v1, p1

    .line 24
    .line 25
    if-nez v3, :cond_0

    .line 26
    .line 27
    const/4 p1, 0x1

    .line 28
    return p1

    .line 29
    :cond_0
    iget-object v0, v0, Lorg/greenrobot/essentials/collections/LongHashMap$Entry;->next:Lorg/greenrobot/essentials/collections/LongHashMap$Entry;

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    const/4 p1, 0x0

    .line 33
    return p1
.end method

.method public entries()[Lorg/greenrobot/essentials/collections/LongHashMap$Entry;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()[",
            "Lorg/greenrobot/essentials/collections/LongHashMap$Entry<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget v0, p0, Lorg/greenrobot/essentials/collections/LongHashMap;->size:I

    .line 2
    .line 3
    new-array v0, v0, [Lorg/greenrobot/essentials/collections/LongHashMap$Entry;

    .line 4
    .line 5
    iget-object v1, p0, Lorg/greenrobot/essentials/collections/LongHashMap;->table:[Lorg/greenrobot/essentials/collections/LongHashMap$Entry;

    .line 6
    .line 7
    array-length v2, v1

    .line 8
    const/4 v3, 0x0

    .line 9
    const/4 v4, 0x0

    .line 10
    :goto_0
    if-ge v3, v2, :cond_1

    .line 11
    .line 12
    aget-object v5, v1, v3

    .line 13
    .line 14
    :goto_1
    if-eqz v5, :cond_0

    .line 15
    .line 16
    add-int/lit8 v6, v4, 0x1

    .line 17
    .line 18
    aput-object v5, v0, v4

    .line 19
    .line 20
    iget-object v5, v5, Lorg/greenrobot/essentials/collections/LongHashMap$Entry;->next:Lorg/greenrobot/essentials/collections/LongHashMap$Entry;

    .line 21
    .line 22
    move v4, v6

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    return-object v0
.end method

.method public get(J)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)TT;"
        }
    .end annotation

    .line 1
    const/16 v0, 0x20

    .line 2
    .line 3
    ushr-long v0, p1, v0

    .line 4
    .line 5
    long-to-int v1, v0

    .line 6
    long-to-int v0, p1

    .line 7
    xor-int/2addr v0, v1

    .line 8
    const v1, 0x7fffffff

    .line 9
    .line 10
    .line 11
    and-int/2addr v0, v1

    .line 12
    iget v1, p0, Lorg/greenrobot/essentials/collections/LongHashMap;->capacity:I

    .line 13
    .line 14
    rem-int/2addr v0, v1

    .line 15
    iget-object v1, p0, Lorg/greenrobot/essentials/collections/LongHashMap;->table:[Lorg/greenrobot/essentials/collections/LongHashMap$Entry;

    .line 16
    .line 17
    aget-object v0, v1, v0

    .line 18
    .line 19
    :goto_0
    if-eqz v0, :cond_1

    .line 20
    .line 21
    iget-wide v1, v0, Lorg/greenrobot/essentials/collections/LongHashMap$Entry;->key:J

    .line 22
    .line 23
    cmp-long v3, v1, p1

    .line 24
    .line 25
    if-nez v3, :cond_0

    .line 26
    .line 27
    iget-object p1, v0, Lorg/greenrobot/essentials/collections/LongHashMap$Entry;->value:Ljava/lang/Object;

    .line 28
    .line 29
    return-object p1

    .line 30
    :cond_0
    iget-object v0, v0, Lorg/greenrobot/essentials/collections/LongHashMap$Entry;->next:Lorg/greenrobot/essentials/collections/LongHashMap$Entry;

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    const/4 p1, 0x0

    .line 34
    return-object p1
.end method

.method public keys()[J
    .locals 9

    .line 1
    iget v0, p0, Lorg/greenrobot/essentials/collections/LongHashMap;->size:I

    .line 2
    .line 3
    new-array v0, v0, [J

    .line 4
    .line 5
    iget-object v1, p0, Lorg/greenrobot/essentials/collections/LongHashMap;->table:[Lorg/greenrobot/essentials/collections/LongHashMap$Entry;

    .line 6
    .line 7
    array-length v2, v1

    .line 8
    const/4 v3, 0x0

    .line 9
    const/4 v4, 0x0

    .line 10
    :goto_0
    if-ge v3, v2, :cond_1

    .line 11
    .line 12
    aget-object v5, v1, v3

    .line 13
    .line 14
    :goto_1
    if-eqz v5, :cond_0

    .line 15
    .line 16
    add-int/lit8 v6, v4, 0x1

    .line 17
    .line 18
    iget-wide v7, v5, Lorg/greenrobot/essentials/collections/LongHashMap$Entry;->key:J

    .line 19
    .line 20
    aput-wide v7, v0, v4

    .line 21
    .line 22
    iget-object v5, v5, Lorg/greenrobot/essentials/collections/LongHashMap$Entry;->next:Lorg/greenrobot/essentials/collections/LongHashMap$Entry;

    .line 23
    .line 24
    move v4, v6

    .line 25
    goto :goto_1

    .line 26
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    return-object v0
.end method

.method public put(JLjava/lang/Object;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JTT;)TT;"
        }
    .end annotation

    .line 1
    const/16 v0, 0x20

    .line 2
    .line 3
    ushr-long v0, p1, v0

    .line 4
    .line 5
    long-to-int v1, v0

    .line 6
    long-to-int v0, p1

    .line 7
    xor-int/2addr v0, v1

    .line 8
    const v1, 0x7fffffff

    .line 9
    .line 10
    .line 11
    and-int/2addr v0, v1

    .line 12
    iget v1, p0, Lorg/greenrobot/essentials/collections/LongHashMap;->capacity:I

    .line 13
    .line 14
    rem-int/2addr v0, v1

    .line 15
    iget-object v1, p0, Lorg/greenrobot/essentials/collections/LongHashMap;->table:[Lorg/greenrobot/essentials/collections/LongHashMap$Entry;

    .line 16
    .line 17
    aget-object v1, v1, v0

    .line 18
    .line 19
    move-object v2, v1

    .line 20
    :goto_0
    if-eqz v2, :cond_1

    .line 21
    .line 22
    iget-wide v3, v2, Lorg/greenrobot/essentials/collections/LongHashMap$Entry;->key:J

    .line 23
    .line 24
    cmp-long v5, v3, p1

    .line 25
    .line 26
    if-nez v5, :cond_0

    .line 27
    .line 28
    iget-object p1, v2, Lorg/greenrobot/essentials/collections/LongHashMap$Entry;->value:Ljava/lang/Object;

    .line 29
    .line 30
    iput-object p3, v2, Lorg/greenrobot/essentials/collections/LongHashMap$Entry;->value:Ljava/lang/Object;

    .line 31
    .line 32
    return-object p1

    .line 33
    :cond_0
    iget-object v2, v2, Lorg/greenrobot/essentials/collections/LongHashMap$Entry;->next:Lorg/greenrobot/essentials/collections/LongHashMap$Entry;

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    iget-object v2, p0, Lorg/greenrobot/essentials/collections/LongHashMap;->table:[Lorg/greenrobot/essentials/collections/LongHashMap$Entry;

    .line 37
    .line 38
    new-instance v3, Lorg/greenrobot/essentials/collections/LongHashMap$Entry;

    .line 39
    .line 40
    invoke-direct {v3, p1, p2, p3, v1}, Lorg/greenrobot/essentials/collections/LongHashMap$Entry;-><init>(JLjava/lang/Object;Lorg/greenrobot/essentials/collections/LongHashMap$Entry;)V

    .line 41
    .line 42
    .line 43
    aput-object v3, v2, v0

    .line 44
    .line 45
    iget p1, p0, Lorg/greenrobot/essentials/collections/LongHashMap;->size:I

    .line 46
    .line 47
    add-int/lit8 p1, p1, 0x1

    .line 48
    .line 49
    iput p1, p0, Lorg/greenrobot/essentials/collections/LongHashMap;->size:I

    .line 50
    .line 51
    iget p1, p0, Lorg/greenrobot/essentials/collections/LongHashMap;->size:I

    .line 52
    .line 53
    iget p2, p0, Lorg/greenrobot/essentials/collections/LongHashMap;->threshold:I

    .line 54
    .line 55
    if-le p1, p2, :cond_2

    .line 56
    .line 57
    iget p1, p0, Lorg/greenrobot/essentials/collections/LongHashMap;->capacity:I

    .line 58
    .line 59
    mul-int/lit8 p1, p1, 0x2

    .line 60
    .line 61
    invoke-virtual {p0, p1}, Lorg/greenrobot/essentials/collections/LongHashMap;->setCapacity(I)V

    .line 62
    .line 63
    .line 64
    :cond_2
    const/4 p1, 0x0

    .line 65
    return-object p1
.end method

.method public remove(J)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)TT;"
        }
    .end annotation

    .line 1
    const/16 v0, 0x20

    .line 2
    .line 3
    ushr-long v0, p1, v0

    .line 4
    .line 5
    long-to-int v1, v0

    .line 6
    long-to-int v0, p1

    .line 7
    xor-int/2addr v0, v1

    .line 8
    const v1, 0x7fffffff

    .line 9
    .line 10
    .line 11
    and-int/2addr v0, v1

    .line 12
    iget v1, p0, Lorg/greenrobot/essentials/collections/LongHashMap;->capacity:I

    .line 13
    .line 14
    rem-int/2addr v0, v1

    .line 15
    iget-object v1, p0, Lorg/greenrobot/essentials/collections/LongHashMap;->table:[Lorg/greenrobot/essentials/collections/LongHashMap$Entry;

    .line 16
    .line 17
    aget-object v1, v1, v0

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    move-object v3, v2

    .line 21
    :goto_0
    if-eqz v1, :cond_2

    .line 22
    .line 23
    iget-object v4, v1, Lorg/greenrobot/essentials/collections/LongHashMap$Entry;->next:Lorg/greenrobot/essentials/collections/LongHashMap$Entry;

    .line 24
    .line 25
    iget-wide v5, v1, Lorg/greenrobot/essentials/collections/LongHashMap$Entry;->key:J

    .line 26
    .line 27
    cmp-long v7, v5, p1

    .line 28
    .line 29
    if-nez v7, :cond_1

    .line 30
    .line 31
    if-nez v3, :cond_0

    .line 32
    .line 33
    iget-object p1, p0, Lorg/greenrobot/essentials/collections/LongHashMap;->table:[Lorg/greenrobot/essentials/collections/LongHashMap$Entry;

    .line 34
    .line 35
    aput-object v4, p1, v0

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_0
    iput-object v4, v3, Lorg/greenrobot/essentials/collections/LongHashMap$Entry;->next:Lorg/greenrobot/essentials/collections/LongHashMap$Entry;

    .line 39
    .line 40
    :goto_1
    iget p1, p0, Lorg/greenrobot/essentials/collections/LongHashMap;->size:I

    .line 41
    .line 42
    add-int/lit8 p1, p1, -0x1

    .line 43
    .line 44
    iput p1, p0, Lorg/greenrobot/essentials/collections/LongHashMap;->size:I

    .line 45
    .line 46
    iget-object p1, v1, Lorg/greenrobot/essentials/collections/LongHashMap$Entry;->value:Ljava/lang/Object;

    .line 47
    .line 48
    return-object p1

    .line 49
    :cond_1
    move-object v3, v1

    .line 50
    move-object v1, v4

    .line 51
    goto :goto_0

    .line 52
    :cond_2
    return-object v2
.end method

.method public reserveRoom(I)V
    .locals 0

    .line 1
    mul-int/lit8 p1, p1, 0x5

    .line 2
    .line 3
    div-int/lit8 p1, p1, 0x3

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lorg/greenrobot/essentials/collections/LongHashMap;->setCapacity(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setCapacity(I)V
    .locals 9

    .line 1
    new-array v0, p1, [Lorg/greenrobot/essentials/collections/LongHashMap$Entry;

    .line 2
    .line 3
    iget-object v1, p0, Lorg/greenrobot/essentials/collections/LongHashMap;->table:[Lorg/greenrobot/essentials/collections/LongHashMap$Entry;

    .line 4
    .line 5
    array-length v2, v1

    .line 6
    const/4 v3, 0x0

    .line 7
    :goto_0
    if-ge v3, v2, :cond_1

    .line 8
    .line 9
    aget-object v4, v1, v3

    .line 10
    .line 11
    :goto_1
    if-eqz v4, :cond_0

    .line 12
    .line 13
    iget-wide v5, v4, Lorg/greenrobot/essentials/collections/LongHashMap$Entry;->key:J

    .line 14
    .line 15
    const/16 v7, 0x20

    .line 16
    .line 17
    ushr-long v7, v5, v7

    .line 18
    .line 19
    long-to-int v8, v7

    .line 20
    long-to-int v6, v5

    .line 21
    xor-int v5, v8, v6

    .line 22
    .line 23
    const v6, 0x7fffffff

    .line 24
    .line 25
    .line 26
    and-int/2addr v5, v6

    .line 27
    rem-int/2addr v5, p1

    .line 28
    iget-object v6, v4, Lorg/greenrobot/essentials/collections/LongHashMap$Entry;->next:Lorg/greenrobot/essentials/collections/LongHashMap$Entry;

    .line 29
    .line 30
    aget-object v7, v0, v5

    .line 31
    .line 32
    iput-object v7, v4, Lorg/greenrobot/essentials/collections/LongHashMap$Entry;->next:Lorg/greenrobot/essentials/collections/LongHashMap$Entry;

    .line 33
    .line 34
    aput-object v4, v0, v5

    .line 35
    .line 36
    move-object v4, v6

    .line 37
    goto :goto_1

    .line 38
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    iput-object v0, p0, Lorg/greenrobot/essentials/collections/LongHashMap;->table:[Lorg/greenrobot/essentials/collections/LongHashMap$Entry;

    .line 42
    .line 43
    iput p1, p0, Lorg/greenrobot/essentials/collections/LongHashMap;->capacity:I

    .line 44
    .line 45
    mul-int/lit8 p1, p1, 0x4

    .line 46
    .line 47
    div-int/lit8 p1, p1, 0x3

    .line 48
    .line 49
    iput p1, p0, Lorg/greenrobot/essentials/collections/LongHashMap;->threshold:I

    .line 50
    .line 51
    return-void
.end method

.method public size()I
    .locals 1

    .line 1
    iget v0, p0, Lorg/greenrobot/essentials/collections/LongHashMap;->size:I

    .line 2
    .line 3
    return v0
.end method
