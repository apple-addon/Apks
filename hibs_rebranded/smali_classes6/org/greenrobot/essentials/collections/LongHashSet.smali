.class public Lorg/greenrobot/essentials/collections/LongHashSet;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lorg/greenrobot/essentials/collections/LongHashSet$Synchronized;,
        Lorg/greenrobot/essentials/collections/LongHashSet$Entry;
    }
.end annotation


# static fields
.field protected static final DEFAULT_CAPACITY:I = 0x10


# instance fields
.field private capacity:I

.field private volatile loadFactor:F

.field private volatile size:I

.field private table:[Lorg/greenrobot/essentials/collections/LongHashSet$Entry;

.field private threshold:I


# direct methods
.method public constructor <init>()V
    .locals 1

    const/16 v0, 0x10

    .line 1
    invoke-direct {p0, v0}, Lorg/greenrobot/essentials/collections/LongHashSet;-><init>(I)V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 2

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const v0, 0x3fa66666    # 1.3f

    .line 3
    iput v0, p0, Lorg/greenrobot/essentials/collections/LongHashSet;->loadFactor:F

    .line 4
    iput p1, p0, Lorg/greenrobot/essentials/collections/LongHashSet;->capacity:I

    int-to-float v0, p1

    .line 5
    iget v1, p0, Lorg/greenrobot/essentials/collections/LongHashSet;->loadFactor:F

    mul-float v0, v0, v1

    const/high16 v1, 0x3f000000    # 0.5f

    add-float/2addr v0, v1

    float-to-int v0, v0

    iput v0, p0, Lorg/greenrobot/essentials/collections/LongHashSet;->threshold:I

    .line 6
    new-array p1, p1, [Lorg/greenrobot/essentials/collections/LongHashSet$Entry;

    iput-object p1, p0, Lorg/greenrobot/essentials/collections/LongHashSet;->table:[Lorg/greenrobot/essentials/collections/LongHashSet$Entry;

    return-void
.end method

.method public static createSynchronized()Lorg/greenrobot/essentials/collections/LongHashSet;
    .locals 2

    .line 1
    new-instance v0, Lorg/greenrobot/essentials/collections/LongHashSet$Synchronized;

    const/16 v1, 0x10

    invoke-direct {v0, v1}, Lorg/greenrobot/essentials/collections/LongHashSet$Synchronized;-><init>(I)V

    return-object v0
.end method

.method public static createSynchronized(I)Lorg/greenrobot/essentials/collections/LongHashSet;
    .locals 1

    .line 2
    new-instance v0, Lorg/greenrobot/essentials/collections/LongHashSet$Synchronized;

    invoke-direct {v0, p0}, Lorg/greenrobot/essentials/collections/LongHashSet$Synchronized;-><init>(I)V

    return-object v0
.end method


# virtual methods
.method public add(J)Z
    .locals 6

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
    iget v1, p0, Lorg/greenrobot/essentials/collections/LongHashSet;->capacity:I

    .line 13
    .line 14
    rem-int/2addr v0, v1

    .line 15
    iget-object v1, p0, Lorg/greenrobot/essentials/collections/LongHashSet;->table:[Lorg/greenrobot/essentials/collections/LongHashSet$Entry;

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
    iget-wide v3, v2, Lorg/greenrobot/essentials/collections/LongHashSet$Entry;->key:J

    .line 23
    .line 24
    cmp-long v5, v3, p1

    .line 25
    .line 26
    if-nez v5, :cond_0

    .line 27
    .line 28
    const/4 p1, 0x0

    .line 29
    return p1

    .line 30
    :cond_0
    iget-object v2, v2, Lorg/greenrobot/essentials/collections/LongHashSet$Entry;->next:Lorg/greenrobot/essentials/collections/LongHashSet$Entry;

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    iget-object v2, p0, Lorg/greenrobot/essentials/collections/LongHashSet;->table:[Lorg/greenrobot/essentials/collections/LongHashSet$Entry;

    .line 34
    .line 35
    new-instance v3, Lorg/greenrobot/essentials/collections/LongHashSet$Entry;

    .line 36
    .line 37
    invoke-direct {v3, p1, p2, v1}, Lorg/greenrobot/essentials/collections/LongHashSet$Entry;-><init>(JLorg/greenrobot/essentials/collections/LongHashSet$Entry;)V

    .line 38
    .line 39
    .line 40
    aput-object v3, v2, v0

    .line 41
    .line 42
    iget p1, p0, Lorg/greenrobot/essentials/collections/LongHashSet;->size:I

    .line 43
    .line 44
    const/4 p2, 0x1

    .line 45
    add-int/2addr p1, p2

    .line 46
    iput p1, p0, Lorg/greenrobot/essentials/collections/LongHashSet;->size:I

    .line 47
    .line 48
    iget p1, p0, Lorg/greenrobot/essentials/collections/LongHashSet;->size:I

    .line 49
    .line 50
    iget v0, p0, Lorg/greenrobot/essentials/collections/LongHashSet;->threshold:I

    .line 51
    .line 52
    if-le p1, v0, :cond_2

    .line 53
    .line 54
    iget p1, p0, Lorg/greenrobot/essentials/collections/LongHashSet;->capacity:I

    .line 55
    .line 56
    mul-int/lit8 p1, p1, 0x2

    .line 57
    .line 58
    invoke-virtual {p0, p1}, Lorg/greenrobot/essentials/collections/LongHashSet;->setCapacity(I)V

    .line 59
    .line 60
    .line 61
    :cond_2
    return p2
.end method

.method public clear()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lorg/greenrobot/essentials/collections/LongHashSet;->size:I

    .line 3
    .line 4
    iget-object v0, p0, Lorg/greenrobot/essentials/collections/LongHashSet;->table:[Lorg/greenrobot/essentials/collections/LongHashSet$Entry;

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

.method public contains(J)Z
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
    iget v1, p0, Lorg/greenrobot/essentials/collections/LongHashSet;->capacity:I

    .line 13
    .line 14
    rem-int/2addr v0, v1

    .line 15
    iget-object v1, p0, Lorg/greenrobot/essentials/collections/LongHashSet;->table:[Lorg/greenrobot/essentials/collections/LongHashSet$Entry;

    .line 16
    .line 17
    aget-object v0, v1, v0

    .line 18
    .line 19
    :goto_0
    if-eqz v0, :cond_1

    .line 20
    .line 21
    iget-wide v1, v0, Lorg/greenrobot/essentials/collections/LongHashSet$Entry;->key:J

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
    iget-object v0, v0, Lorg/greenrobot/essentials/collections/LongHashSet$Entry;->next:Lorg/greenrobot/essentials/collections/LongHashSet$Entry;

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    const/4 p1, 0x0

    .line 33
    return p1
.end method

.method public keys()[J
    .locals 9

    .line 1
    iget v0, p0, Lorg/greenrobot/essentials/collections/LongHashSet;->size:I

    .line 2
    .line 3
    new-array v0, v0, [J

    .line 4
    .line 5
    iget-object v1, p0, Lorg/greenrobot/essentials/collections/LongHashSet;->table:[Lorg/greenrobot/essentials/collections/LongHashSet$Entry;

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
    iget-wide v7, v5, Lorg/greenrobot/essentials/collections/LongHashSet$Entry;->key:J

    .line 19
    .line 20
    aput-wide v7, v0, v4

    .line 21
    .line 22
    iget-object v5, v5, Lorg/greenrobot/essentials/collections/LongHashSet$Entry;->next:Lorg/greenrobot/essentials/collections/LongHashSet$Entry;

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

.method public remove(J)Z
    .locals 7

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
    iget v1, p0, Lorg/greenrobot/essentials/collections/LongHashSet;->capacity:I

    .line 13
    .line 14
    rem-int/2addr v0, v1

    .line 15
    iget-object v1, p0, Lorg/greenrobot/essentials/collections/LongHashSet;->table:[Lorg/greenrobot/essentials/collections/LongHashSet$Entry;

    .line 16
    .line 17
    aget-object v1, v1, v0

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    :goto_0
    if-eqz v1, :cond_2

    .line 21
    .line 22
    iget-object v3, v1, Lorg/greenrobot/essentials/collections/LongHashSet$Entry;->next:Lorg/greenrobot/essentials/collections/LongHashSet$Entry;

    .line 23
    .line 24
    iget-wide v4, v1, Lorg/greenrobot/essentials/collections/LongHashSet$Entry;->key:J

    .line 25
    .line 26
    cmp-long v6, v4, p1

    .line 27
    .line 28
    if-nez v6, :cond_1

    .line 29
    .line 30
    if-nez v2, :cond_0

    .line 31
    .line 32
    iget-object p1, p0, Lorg/greenrobot/essentials/collections/LongHashSet;->table:[Lorg/greenrobot/essentials/collections/LongHashSet$Entry;

    .line 33
    .line 34
    aput-object v3, p1, v0

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_0
    iput-object v3, v2, Lorg/greenrobot/essentials/collections/LongHashSet$Entry;->next:Lorg/greenrobot/essentials/collections/LongHashSet$Entry;

    .line 38
    .line 39
    :goto_1
    iget p1, p0, Lorg/greenrobot/essentials/collections/LongHashSet;->size:I

    .line 40
    .line 41
    const/4 p2, 0x1

    .line 42
    sub-int/2addr p1, p2

    .line 43
    iput p1, p0, Lorg/greenrobot/essentials/collections/LongHashSet;->size:I

    .line 44
    .line 45
    return p2

    .line 46
    :cond_1
    move-object v2, v1

    .line 47
    move-object v1, v3

    .line 48
    goto :goto_0

    .line 49
    :cond_2
    const/4 p1, 0x0

    .line 50
    return p1
.end method

.method public reserveRoom(I)V
    .locals 1

    .line 1
    int-to-float p1, p1

    .line 2
    iget v0, p0, Lorg/greenrobot/essentials/collections/LongHashSet;->loadFactor:F

    .line 3
    .line 4
    mul-float p1, p1, v0

    .line 5
    .line 6
    const v0, 0x3fa66666    # 1.3f

    .line 7
    .line 8
    .line 9
    mul-float p1, p1, v0

    .line 10
    .line 11
    const/high16 v0, 0x3f000000    # 0.5f

    .line 12
    .line 13
    add-float/2addr p1, v0

    .line 14
    float-to-int p1, p1

    .line 15
    invoke-virtual {p0, p1}, Lorg/greenrobot/essentials/collections/LongHashSet;->setCapacity(I)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public setCapacity(I)V
    .locals 9

    .line 1
    new-array v0, p1, [Lorg/greenrobot/essentials/collections/LongHashSet$Entry;

    .line 2
    .line 3
    iget-object v1, p0, Lorg/greenrobot/essentials/collections/LongHashSet;->table:[Lorg/greenrobot/essentials/collections/LongHashSet$Entry;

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
    iget-wide v5, v4, Lorg/greenrobot/essentials/collections/LongHashSet$Entry;->key:J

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
    iget-object v6, v4, Lorg/greenrobot/essentials/collections/LongHashSet$Entry;->next:Lorg/greenrobot/essentials/collections/LongHashSet$Entry;

    .line 29
    .line 30
    aget-object v7, v0, v5

    .line 31
    .line 32
    iput-object v7, v4, Lorg/greenrobot/essentials/collections/LongHashSet$Entry;->next:Lorg/greenrobot/essentials/collections/LongHashSet$Entry;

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
    iput-object v0, p0, Lorg/greenrobot/essentials/collections/LongHashSet;->table:[Lorg/greenrobot/essentials/collections/LongHashSet$Entry;

    .line 42
    .line 43
    iput p1, p0, Lorg/greenrobot/essentials/collections/LongHashSet;->capacity:I

    .line 44
    .line 45
    int-to-float p1, p1

    .line 46
    iget v0, p0, Lorg/greenrobot/essentials/collections/LongHashSet;->loadFactor:F

    .line 47
    .line 48
    mul-float p1, p1, v0

    .line 49
    .line 50
    const/high16 v0, 0x3f000000    # 0.5f

    .line 51
    .line 52
    add-float/2addr p1, v0

    .line 53
    float-to-int p1, p1

    .line 54
    iput p1, p0, Lorg/greenrobot/essentials/collections/LongHashSet;->threshold:I

    .line 55
    .line 56
    return-void
.end method

.method public setLoadFactor(F)V
    .locals 0

    .line 1
    iput p1, p0, Lorg/greenrobot/essentials/collections/LongHashSet;->loadFactor:F

    .line 2
    .line 3
    return-void
.end method

.method public size()I
    .locals 1

    .line 1
    iget v0, p0, Lorg/greenrobot/essentials/collections/LongHashSet;->size:I

    .line 2
    .line 3
    return v0
.end method
