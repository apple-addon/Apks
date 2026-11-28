.class public Lcom/hiby/music/smartlink/hl/ExtraArgs;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private mHandle:I

.field private mInList:[B

.field private mOutList:[B

.field private mServiceActionId:I


# direct methods
.method public constructor <init>(II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/hiby/music/smartlink/hl/ExtraArgs;->mHandle:I

    .line 5
    .line 6
    iput p2, p0, Lcom/hiby/music/smartlink/hl/ExtraArgs;->mServiceActionId:I

    .line 7
    .line 8
    const/4 p1, 0x1

    .line 9
    invoke-static {p2, p1}, Lcom/hiby/music/smartlink/hl/HlTools;->initDataList(IZ)[B

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iput-object p1, p0, Lcom/hiby/music/smartlink/hl/ExtraArgs;->mInList:[B

    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    invoke-static {p2, p1}, Lcom/hiby/music/smartlink/hl/HlTools;->initDataList(IZ)[B

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iput-object p1, p0, Lcom/hiby/music/smartlink/hl/ExtraArgs;->mOutList:[B

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public getHandle()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/hiby/music/smartlink/hl/ExtraArgs;->mHandle:I

    .line 2
    .line 3
    return v0
.end method

.method public getInList()[B
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/hl/ExtraArgs;->mInList:[B

    .line 2
    .line 3
    return-object v0
.end method

.method public getOutList()[B
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/hl/ExtraArgs;->mOutList:[B

    .line 2
    .line 3
    return-object v0
.end method

.method public getServiceActionId()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/hiby/music/smartlink/hl/ExtraArgs;->mServiceActionId:I

    .line 2
    .line 3
    return v0
.end method

.method public setHandle(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/hiby/music/smartlink/hl/ExtraArgs;->mHandle:I

    .line 2
    .line 3
    return-void
.end method

.method public setInList([B)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/hl/ExtraArgs;->mInList:[B

    .line 2
    .line 3
    return-void
.end method

.method public setOutList([B)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/hl/ExtraArgs;->mOutList:[B

    .line 2
    .line 3
    return-void
.end method

.method public setServiceActionId(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/hiby/music/smartlink/hl/ExtraArgs;->mServiceActionId:I

    .line 2
    .line 3
    return-void
.end method
