.class public Lcom/auraudio/music/media/api/util/RequestMappingUtil$ReqRouter;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/media/api/util/RequestMappingUtil;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "ReqRouter"
.end annotation


# instance fields
.field private actionMethod:[Lcom/auraudio/music/media/api/annation/RequestMethod;

.field private controller:Lcom/auraudio/music/media/api/controller/BaseController;

.field private controllerMethod:Ljava/lang/reflect/Method;

.field private routerRegex:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;[Lcom/auraudio/music/media/api/annation/RequestMethod;Lcom/auraudio/music/media/api/controller/BaseController;Ljava/lang/reflect/Method;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/media/api/util/RequestMappingUtil$ReqRouter;->routerRegex:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/media/api/util/RequestMappingUtil$ReqRouter;->actionMethod:[Lcom/auraudio/music/media/api/annation/RequestMethod;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/auraudio/music/media/api/util/RequestMappingUtil$ReqRouter;->controller:Lcom/auraudio/music/media/api/controller/BaseController;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/auraudio/music/media/api/util/RequestMappingUtil$ReqRouter;->controllerMethod:Ljava/lang/reflect/Method;

    .line 11
    .line 12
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
    check-cast p1, Lcom/auraudio/music/media/api/util/RequestMappingUtil$ReqRouter;

    .line 18
    .line 19
    iget-object v0, p0, Lcom/auraudio/music/media/api/util/RequestMappingUtil$ReqRouter;->routerRegex:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v1, p1, Lcom/auraudio/music/media/api/util/RequestMappingUtil$ReqRouter;->routerRegex:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_2

    .line 28
    .line 29
    return v2

    .line 30
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/media/api/util/RequestMappingUtil$ReqRouter;->actionMethod:[Lcom/auraudio/music/media/api/annation/RequestMethod;

    .line 31
    .line 32
    iget-object v1, p1, Lcom/auraudio/music/media/api/util/RequestMappingUtil$ReqRouter;->actionMethod:[Lcom/auraudio/music/media/api/annation/RequestMethod;

    .line 33
    .line 34
    invoke-static {v0, v1}, Ljava/util/Arrays;->equals([Ljava/lang/Object;[Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-nez v0, :cond_3

    .line 39
    .line 40
    return v2

    .line 41
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/media/api/util/RequestMappingUtil$ReqRouter;->controller:Lcom/auraudio/music/media/api/controller/BaseController;

    .line 42
    .line 43
    iget-object v1, p1, Lcom/auraudio/music/media/api/util/RequestMappingUtil$ReqRouter;->controller:Lcom/auraudio/music/media/api/controller/BaseController;

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-nez v0, :cond_4

    .line 50
    .line 51
    return v2

    .line 52
    :cond_4
    iget-object v0, p0, Lcom/auraudio/music/media/api/util/RequestMappingUtil$ReqRouter;->controllerMethod:Ljava/lang/reflect/Method;

    .line 53
    .line 54
    iget-object p1, p1, Lcom/auraudio/music/media/api/util/RequestMappingUtil$ReqRouter;->controllerMethod:Ljava/lang/reflect/Method;

    .line 55
    .line 56
    invoke-virtual {v0, p1}, Ljava/lang/reflect/Method;->equals(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    return p1
.end method

.method public getActionMethod()[Lcom/auraudio/music/media/api/annation/RequestMethod;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/media/api/util/RequestMappingUtil$ReqRouter;->actionMethod:[Lcom/auraudio/music/media/api/annation/RequestMethod;

    .line 2
    .line 3
    return-object v0
.end method

.method public getController()Lcom/auraudio/music/media/api/controller/BaseController;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/media/api/util/RequestMappingUtil$ReqRouter;->controller:Lcom/auraudio/music/media/api/controller/BaseController;

    .line 2
    .line 3
    return-object v0
.end method

.method public getControllerMethod()Ljava/lang/reflect/Method;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/media/api/util/RequestMappingUtil$ReqRouter;->controllerMethod:Ljava/lang/reflect/Method;

    .line 2
    .line 3
    return-object v0
.end method

.method public getRouterRegex()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/media/api/util/RequestMappingUtil$ReqRouter;->routerRegex:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public hashCode()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/media/api/util/RequestMappingUtil$ReqRouter;->routerRegex:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 8
    .line 9
    iget-object v1, p0, Lcom/auraudio/music/media/api/util/RequestMappingUtil$ReqRouter;->actionMethod:[Lcom/auraudio/music/media/api/annation/RequestMethod;

    .line 10
    .line 11
    invoke-static {v1}, Ljava/util/Arrays;->hashCode([Ljava/lang/Object;)I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    add-int/2addr v0, v1

    .line 16
    mul-int/lit8 v0, v0, 0x1f

    .line 17
    .line 18
    iget-object v1, p0, Lcom/auraudio/music/media/api/util/RequestMappingUtil$ReqRouter;->controller:Lcom/auraudio/music/media/api/controller/BaseController;

    .line 19
    .line 20
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    add-int/2addr v0, v1

    .line 25
    mul-int/lit8 v0, v0, 0x1f

    .line 26
    .line 27
    iget-object v1, p0, Lcom/auraudio/music/media/api/util/RequestMappingUtil$ReqRouter;->controllerMethod:Ljava/lang/reflect/Method;

    .line 28
    .line 29
    invoke-virtual {v1}, Ljava/lang/reflect/Method;->hashCode()I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    add-int/2addr v0, v1

    .line 34
    return v0
.end method
