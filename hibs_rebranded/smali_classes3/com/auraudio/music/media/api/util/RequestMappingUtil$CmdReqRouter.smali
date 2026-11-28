.class public Lcom/auraudio/music/media/api/util/RequestMappingUtil$CmdReqRouter;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/media/api/util/RequestMappingUtil;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "CmdReqRouter"
.end annotation


# instance fields
.field private cmd:I

.field private controller:Lcom/auraudio/music/media/api/controller/BaseController;

.field private controllerMethod:Ljava/lang/reflect/Method;


# direct methods
.method public constructor <init>(ILcom/auraudio/music/media/api/controller/BaseController;Ljava/lang/reflect/Method;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/auraudio/music/media/api/util/RequestMappingUtil$CmdReqRouter;->cmd:I

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/media/api/util/RequestMappingUtil$CmdReqRouter;->controller:Lcom/auraudio/music/media/api/controller/BaseController;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/auraudio/music/media/api/util/RequestMappingUtil$CmdReqRouter;->controllerMethod:Ljava/lang/reflect/Method;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 3

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    return p1

    .line 5
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const/4 v2, 0x0

    .line 14
    if-eq v0, v1, :cond_1

    .line 15
    .line 16
    return v2

    .line 17
    :cond_1
    check-cast p1, Lcom/auraudio/music/media/api/util/RequestMappingUtil$CmdReqRouter;

    .line 18
    .line 19
    iget v0, p0, Lcom/auraudio/music/media/api/util/RequestMappingUtil$CmdReqRouter;->cmd:I

    .line 20
    .line 21
    iget v1, p1, Lcom/auraudio/music/media/api/util/RequestMappingUtil$CmdReqRouter;->cmd:I

    .line 22
    .line 23
    if-eq v0, v1, :cond_2

    .line 24
    .line 25
    return v2

    .line 26
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/media/api/util/RequestMappingUtil$CmdReqRouter;->controller:Lcom/auraudio/music/media/api/controller/BaseController;

    .line 27
    .line 28
    iget-object v1, p1, Lcom/auraudio/music/media/api/util/RequestMappingUtil$CmdReqRouter;->controller:Lcom/auraudio/music/media/api/controller/BaseController;

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-nez v0, :cond_3

    .line 35
    .line 36
    return v2

    .line 37
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/media/api/util/RequestMappingUtil$CmdReqRouter;->controllerMethod:Ljava/lang/reflect/Method;

    .line 38
    .line 39
    iget-object p1, p1, Lcom/auraudio/music/media/api/util/RequestMappingUtil$CmdReqRouter;->controllerMethod:Ljava/lang/reflect/Method;

    .line 40
    .line 41
    invoke-virtual {v0, p1}, Ljava/lang/reflect/Method;->equals(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    return p1
.end method

.method public getCmd()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/media/api/util/RequestMappingUtil$CmdReqRouter;->cmd:I

    .line 2
    .line 3
    return v0
.end method

.method public getController()Lcom/auraudio/music/media/api/controller/BaseController;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/media/api/util/RequestMappingUtil$CmdReqRouter;->controller:Lcom/auraudio/music/media/api/controller/BaseController;

    .line 2
    .line 3
    return-object v0
.end method

.method public getControllerMethod()Ljava/lang/reflect/Method;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/media/api/util/RequestMappingUtil$CmdReqRouter;->controllerMethod:Ljava/lang/reflect/Method;

    .line 2
    .line 3
    return-object v0
.end method

.method public hashCode()I
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/media/api/util/RequestMappingUtil$CmdReqRouter;->cmd:I

    .line 2
    .line 3
    mul-int/lit16 v0, v0, 0x3c1

    .line 4
    .line 5
    iget-object v1, p0, Lcom/auraudio/music/media/api/util/RequestMappingUtil$CmdReqRouter;->controller:Lcom/auraudio/music/media/api/controller/BaseController;

    .line 6
    .line 7
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    add-int/2addr v0, v1

    .line 12
    mul-int/lit8 v0, v0, 0x1f

    .line 13
    .line 14
    iget-object v1, p0, Lcom/auraudio/music/media/api/util/RequestMappingUtil$CmdReqRouter;->controllerMethod:Ljava/lang/reflect/Method;

    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/lang/reflect/Method;->hashCode()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    add-int/2addr v0, v1

    .line 21
    return v0
.end method
