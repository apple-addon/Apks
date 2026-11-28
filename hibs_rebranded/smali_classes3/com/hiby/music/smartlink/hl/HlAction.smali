.class public Lcom/hiby/music/smartlink/hl/HlAction;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public mId:I

.field public mInValue:[Lcom/hiby/music/smartlink/hl/HLBasicValue;

.field public mName:Ljava/lang/String;

.field public mOutValue:[Lcom/hiby/music/smartlink/hl/HLBasicValue;

.field public mParentId:I

.field public mPriority:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    .line 2
    iput v0, p0, Lcom/hiby/music/smartlink/hl/HlAction;->mPriority:I

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;I)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/hiby/music/smartlink/hl/HlAction;->mName:Ljava/lang/String;

    .line 5
    iput p2, p0, Lcom/hiby/music/smartlink/hl/HlAction;->mId:I

    const/4 p1, 0x1

    .line 6
    iput p1, p0, Lcom/hiby/music/smartlink/hl/HlAction;->mPriority:I

    return-void
.end method

.method public static createActionBookNotifys()Lcom/hiby/music/smartlink/hl/HlAction;
    .locals 2

    .line 1
    new-instance v0, Lcom/hiby/music/smartlink/hl/HlAction;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/hiby/music/smartlink/hl/HlAction;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x7

    .line 7
    iput v1, v0, Lcom/hiby/music/smartlink/hl/HlAction;->mId:I

    .line 8
    .line 9
    const v1, 0xc500

    .line 10
    .line 11
    .line 12
    iput v1, v0, Lcom/hiby/music/smartlink/hl/HlAction;->mParentId:I

    .line 13
    .line 14
    const-string v1, "BookNotifys"

    .line 15
    .line 16
    iput-object v1, v0, Lcom/hiby/music/smartlink/hl/HlAction;->mName:Ljava/lang/String;

    .line 17
    .line 18
    return-object v0
.end method

.method public static createActionDisconnect()Lcom/hiby/music/smartlink/hl/HlAction;
    .locals 4

    .line 1
    new-instance v0, Lcom/hiby/music/smartlink/hl/HlAction;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/hiby/music/smartlink/hl/HlAction;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x4

    .line 7
    iput v1, v0, Lcom/hiby/music/smartlink/hl/HlAction;->mId:I

    .line 8
    .line 9
    const v1, 0xc500

    .line 10
    .line 11
    .line 12
    iput v1, v0, Lcom/hiby/music/smartlink/hl/HlAction;->mParentId:I

    .line 13
    .line 14
    const-string v1, "Disconnect"

    .line 15
    .line 16
    iput-object v1, v0, Lcom/hiby/music/smartlink/hl/HlAction;->mName:Ljava/lang/String;

    .line 17
    .line 18
    const/4 v1, 0x1

    .line 19
    iput v1, v0, Lcom/hiby/music/smartlink/hl/HlAction;->mPriority:I

    .line 20
    .line 21
    new-array v1, v1, [Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 22
    .line 23
    iput-object v1, v0, Lcom/hiby/music/smartlink/hl/HlAction;->mInValue:[Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 24
    .line 25
    new-instance v2, Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 26
    .line 27
    invoke-direct {v2}, Lcom/hiby/music/smartlink/hl/HLBasicValue;-><init>()V

    .line 28
    .line 29
    .line 30
    const/4 v3, 0x0

    .line 31
    aput-object v2, v1, v3

    .line 32
    .line 33
    iget-object v1, v0, Lcom/hiby/music/smartlink/hl/HlAction;->mInValue:[Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 34
    .line 35
    aget-object v1, v1, v3

    .line 36
    .line 37
    const/16 v2, 0xe

    .line 38
    .line 39
    invoke-virtual {v1, v2}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->setType(I)V

    .line 40
    .line 41
    .line 42
    return-object v0
.end method

.method public static createActionDiscoveryActions(I)Lcom/hiby/music/smartlink/hl/HlAction;
    .locals 4

    .line 1
    new-instance v0, Lcom/hiby/music/smartlink/hl/HlAction;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/hiby/music/smartlink/hl/HlAction;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x6

    .line 7
    iput v1, v0, Lcom/hiby/music/smartlink/hl/HlAction;->mId:I

    .line 8
    .line 9
    const v1, 0xc500

    .line 10
    .line 11
    .line 12
    iput v1, v0, Lcom/hiby/music/smartlink/hl/HlAction;->mParentId:I

    .line 13
    .line 14
    const-string v1, "DiscoveryActions"

    .line 15
    .line 16
    iput-object v1, v0, Lcom/hiby/music/smartlink/hl/HlAction;->mName:Ljava/lang/String;

    .line 17
    .line 18
    const/4 v1, 0x1

    .line 19
    iput v1, v0, Lcom/hiby/music/smartlink/hl/HlAction;->mPriority:I

    .line 20
    .line 21
    new-array v1, v1, [Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 22
    .line 23
    iput-object v1, v0, Lcom/hiby/music/smartlink/hl/HlAction;->mInValue:[Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 24
    .line 25
    new-instance v2, Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 26
    .line 27
    invoke-direct {v2}, Lcom/hiby/music/smartlink/hl/HLBasicValue;-><init>()V

    .line 28
    .line 29
    .line 30
    const/4 v3, 0x0

    .line 31
    aput-object v2, v1, v3

    .line 32
    .line 33
    iget-object v1, v0, Lcom/hiby/music/smartlink/hl/HlAction;->mInValue:[Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 34
    .line 35
    aget-object v1, v1, v3

    .line 36
    .line 37
    const/4 v2, 0x4

    .line 38
    invoke-virtual {v1, v2}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->setType(I)V

    .line 39
    .line 40
    .line 41
    iget-object v1, v0, Lcom/hiby/music/smartlink/hl/HlAction;->mInValue:[Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 42
    .line 43
    aget-object v1, v1, v3

    .line 44
    .line 45
    invoke-virtual {v1, p0}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->setInt(I)V

    .line 46
    .line 47
    .line 48
    return-object v0
.end method

.method public static createActionDiscoveryServices()Lcom/hiby/music/smartlink/hl/HlAction;
    .locals 4

    .line 1
    new-instance v0, Lcom/hiby/music/smartlink/hl/HlAction;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/hiby/music/smartlink/hl/HlAction;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x5

    .line 7
    iput v1, v0, Lcom/hiby/music/smartlink/hl/HlAction;->mId:I

    .line 8
    .line 9
    const v1, 0xc500

    .line 10
    .line 11
    .line 12
    iput v1, v0, Lcom/hiby/music/smartlink/hl/HlAction;->mParentId:I

    .line 13
    .line 14
    const-string v1, "DiscoveryServices"

    .line 15
    .line 16
    iput-object v1, v0, Lcom/hiby/music/smartlink/hl/HlAction;->mName:Ljava/lang/String;

    .line 17
    .line 18
    const/4 v1, 0x1

    .line 19
    iput v1, v0, Lcom/hiby/music/smartlink/hl/HlAction;->mPriority:I

    .line 20
    .line 21
    new-array v1, v1, [Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 22
    .line 23
    iput-object v1, v0, Lcom/hiby/music/smartlink/hl/HlAction;->mInValue:[Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 24
    .line 25
    new-instance v2, Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 26
    .line 27
    invoke-direct {v2}, Lcom/hiby/music/smartlink/hl/HLBasicValue;-><init>()V

    .line 28
    .line 29
    .line 30
    const/4 v3, 0x0

    .line 31
    aput-object v2, v1, v3

    .line 32
    .line 33
    iget-object v1, v0, Lcom/hiby/music/smartlink/hl/HlAction;->mInValue:[Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 34
    .line 35
    aget-object v1, v1, v3

    .line 36
    .line 37
    const/16 v2, 0xe

    .line 38
    .line 39
    invoke-virtual {v1, v2}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->setType(I)V

    .line 40
    .line 41
    .line 42
    return-object v0
.end method


# virtual methods
.method public getInValues()[Lcom/hiby/music/smartlink/hl/HLBasicValue;
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/hl/HlAction;->mInValue:[Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget v0, p0, Lcom/hiby/music/smartlink/hl/HlAction;->mParentId:I

    .line 6
    .line 7
    shl-int/lit8 v0, v0, 0x10

    .line 8
    .line 9
    const/high16 v1, -0x10000

    .line 10
    .line 11
    and-int/2addr v0, v1

    .line 12
    iget v1, p0, Lcom/hiby/music/smartlink/hl/HlAction;->mId:I

    .line 13
    .line 14
    or-int/2addr v0, v1

    .line 15
    const/4 v1, 0x1

    .line 16
    invoke-static {v0, v1}, Lcom/hiby/music/smartlink/hl/HlTools;->initDataList(IZ)[B

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    array-length v1, v0

    .line 23
    new-array v1, v1, [Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 24
    .line 25
    iput-object v1, p0, Lcom/hiby/music/smartlink/hl/HlAction;->mInValue:[Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 26
    .line 27
    const/4 v1, 0x0

    .line 28
    :goto_0
    array-length v2, v0

    .line 29
    if-ge v1, v2, :cond_0

    .line 30
    .line 31
    aget-byte v2, v0, v1

    .line 32
    .line 33
    iget-object v3, p0, Lcom/hiby/music/smartlink/hl/HlAction;->mInValue:[Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 34
    .line 35
    new-instance v4, Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 36
    .line 37
    invoke-direct {v4}, Lcom/hiby/music/smartlink/hl/HLBasicValue;-><init>()V

    .line 38
    .line 39
    .line 40
    aput-object v4, v3, v1

    .line 41
    .line 42
    iget-object v3, p0, Lcom/hiby/music/smartlink/hl/HlAction;->mInValue:[Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 43
    .line 44
    aget-object v3, v3, v1

    .line 45
    .line 46
    invoke-virtual {v3, v2}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->setType(I)V

    .line 47
    .line 48
    .line 49
    add-int/lit8 v1, v1, 0x1

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_0
    iget-object v0, p0, Lcom/hiby/music/smartlink/hl/HlAction;->mInValue:[Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 53
    .line 54
    return-object v0
.end method

.method public getOutValues()[Lcom/hiby/music/smartlink/hl/HLBasicValue;
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/hl/HlAction;->mOutValue:[Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget v0, p0, Lcom/hiby/music/smartlink/hl/HlAction;->mParentId:I

    .line 6
    .line 7
    shl-int/lit8 v0, v0, 0x10

    .line 8
    .line 9
    const/high16 v1, -0x10000

    .line 10
    .line 11
    and-int/2addr v0, v1

    .line 12
    iget v1, p0, Lcom/hiby/music/smartlink/hl/HlAction;->mId:I

    .line 13
    .line 14
    or-int/2addr v0, v1

    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-static {v0, v1}, Lcom/hiby/music/smartlink/hl/HlTools;->initDataList(IZ)[B

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    array-length v2, v0

    .line 23
    new-array v2, v2, [Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 24
    .line 25
    iput-object v2, p0, Lcom/hiby/music/smartlink/hl/HlAction;->mOutValue:[Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 26
    .line 27
    :goto_0
    array-length v2, v0

    .line 28
    if-ge v1, v2, :cond_0

    .line 29
    .line 30
    aget-byte v2, v0, v1

    .line 31
    .line 32
    iget-object v3, p0, Lcom/hiby/music/smartlink/hl/HlAction;->mOutValue:[Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 33
    .line 34
    new-instance v4, Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 35
    .line 36
    invoke-direct {v4}, Lcom/hiby/music/smartlink/hl/HLBasicValue;-><init>()V

    .line 37
    .line 38
    .line 39
    aput-object v4, v3, v1

    .line 40
    .line 41
    iget-object v3, p0, Lcom/hiby/music/smartlink/hl/HlAction;->mOutValue:[Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 42
    .line 43
    aget-object v3, v3, v1

    .line 44
    .line 45
    invoke-virtual {v3, v2}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->setType(I)V

    .line 46
    .line 47
    .line 48
    add-int/lit8 v1, v1, 0x1

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_0
    iget-object v0, p0, Lcom/hiby/music/smartlink/hl/HlAction;->mInValue:[Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 52
    .line 53
    return-object v0
.end method

.method public serviceActionId()I
    .locals 2

    .line 1
    iget v0, p0, Lcom/hiby/music/smartlink/hl/HlAction;->mParentId:I

    .line 2
    .line 3
    shl-int/lit8 v0, v0, 0x10

    .line 4
    .line 5
    const/high16 v1, -0x10000

    .line 6
    .line 7
    and-int/2addr v0, v1

    .line 8
    iget v1, p0, Lcom/hiby/music/smartlink/hl/HlAction;->mId:I

    .line 9
    .line 10
    or-int/2addr v0, v1

    .line 11
    return v0
.end method
