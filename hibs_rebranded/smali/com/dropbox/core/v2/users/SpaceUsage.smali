.class public Lcom/dropbox/core/v2/users/SpaceUsage;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/dropbox/core/v2/users/SpaceUsage$Serializer;
    }
.end annotation


# instance fields
.field protected final allocation:Lcom/dropbox/core/v2/users/SpaceAllocation;

.field protected final used:J


# direct methods
.method public constructor <init>(JLcom/dropbox/core/v2/users/SpaceAllocation;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, Lcom/dropbox/core/v2/users/SpaceUsage;->used:J

    .line 5
    .line 6
    if-eqz p3, :cond_0

    .line 7
    .line 8
    iput-object p3, p0, Lcom/dropbox/core/v2/users/SpaceUsage;->allocation:Lcom/dropbox/core/v2/users/SpaceAllocation;

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 12
    .line 13
    const-string p2, "Required value for \'allocation\' is null"

    .line 14
    .line 15
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    throw p1
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p1, p0, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    const/4 v2, 0x0

    .line 18
    if-eqz v1, :cond_3

    .line 19
    .line 20
    check-cast p1, Lcom/dropbox/core/v2/users/SpaceUsage;

    .line 21
    .line 22
    iget-wide v3, p0, Lcom/dropbox/core/v2/users/SpaceUsage;->used:J

    .line 23
    .line 24
    iget-wide v5, p1, Lcom/dropbox/core/v2/users/SpaceUsage;->used:J

    .line 25
    .line 26
    cmp-long v1, v3, v5

    .line 27
    .line 28
    if-nez v1, :cond_1

    .line 29
    .line 30
    iget-object v1, p0, Lcom/dropbox/core/v2/users/SpaceUsage;->allocation:Lcom/dropbox/core/v2/users/SpaceAllocation;

    .line 31
    .line 32
    iget-object p1, p1, Lcom/dropbox/core/v2/users/SpaceUsage;->allocation:Lcom/dropbox/core/v2/users/SpaceAllocation;

    .line 33
    .line 34
    if-eq v1, p1, :cond_2

    .line 35
    .line 36
    invoke-virtual {v1, p1}, Lcom/dropbox/core/v2/users/SpaceAllocation;->equals(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    if-eqz p1, :cond_1

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    const/4 v0, 0x0

    .line 44
    :cond_2
    :goto_0
    return v0

    .line 45
    :cond_3
    return v2
.end method

.method public getAllocation()Lcom/dropbox/core/v2/users/SpaceAllocation;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/dropbox/core/v2/users/SpaceUsage;->allocation:Lcom/dropbox/core/v2/users/SpaceAllocation;

    .line 2
    .line 3
    return-object v0
.end method

.method public getUsed()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/dropbox/core/v2/users/SpaceUsage;->used:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public hashCode()I
    .locals 4

    .line 1
    iget-wide v0, p0, Lcom/dropbox/core/v2/users/SpaceUsage;->used:J

    .line 2
    .line 3
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/dropbox/core/v2/users/SpaceUsage;->allocation:Lcom/dropbox/core/v2/users/SpaceAllocation;

    .line 8
    .line 9
    const/4 v2, 0x2

    .line 10
    new-array v2, v2, [Ljava/lang/Object;

    .line 11
    .line 12
    const/4 v3, 0x0

    .line 13
    aput-object v0, v2, v3

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    aput-object v1, v2, v0

    .line 17
    .line 18
    invoke-static {v2}, Ljava/util/Arrays;->hashCode([Ljava/lang/Object;)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    sget-object v0, Lcom/dropbox/core/v2/users/SpaceUsage$Serializer;->INSTANCE:Lcom/dropbox/core/v2/users/SpaceUsage$Serializer;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, p0, v1}, Lcom/dropbox/core/stone/StoneSerializer;->serialize(Ljava/lang/Object;Z)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    return-object v0
.end method

.method public toStringMultiline()Ljava/lang/String;
    .locals 2

    .line 1
    sget-object v0, Lcom/dropbox/core/v2/users/SpaceUsage$Serializer;->INSTANCE:Lcom/dropbox/core/v2/users/SpaceUsage$Serializer;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, p0, v1}, Lcom/dropbox/core/stone/StoneSerializer;->serialize(Ljava/lang/Object;Z)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    return-object v0
.end method
