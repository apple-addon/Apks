.class public abstract Ljavax/ws/rs/core/Response;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ljavax/ws/rs/core/Response$Status;,
        Ljavax/ws/rs/core/Response$StatusType;,
        Ljavax/ws/rs/core/Response$ResponseBuilder;
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static created(Ljava/net/URI;)Ljavax/ws/rs/core/Response$ResponseBuilder;
    .locals 1

    .line 1
    sget-object v0, Ljavax/ws/rs/core/Response$Status;->CREATED:Ljavax/ws/rs/core/Response$Status;

    .line 2
    .line 3
    invoke-static {v0}, Ljavax/ws/rs/core/Response;->status(Ljavax/ws/rs/core/Response$Status;)Ljavax/ws/rs/core/Response$ResponseBuilder;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p0}, Ljavax/ws/rs/core/Response$ResponseBuilder;->location(Ljava/net/URI;)Ljavax/ws/rs/core/Response$ResponseBuilder;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static fromResponse(Ljavax/ws/rs/core/Response;)Ljavax/ws/rs/core/Response$ResponseBuilder;
    .locals 5

    .line 1
    invoke-virtual {p0}, Ljavax/ws/rs/core/Response;->getStatus()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {v0}, Ljavax/ws/rs/core/Response;->status(I)Ljavax/ws/rs/core/Response$ResponseBuilder;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0}, Ljavax/ws/rs/core/Response;->getEntity()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v0, v1}, Ljavax/ws/rs/core/Response$ResponseBuilder;->entity(Ljava/lang/Object;)Ljavax/ws/rs/core/Response$ResponseBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Ljavax/ws/rs/core/Response;->getMetadata()Ljavax/ws/rs/core/MultivaluedMap;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-interface {v1}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    :cond_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    if-eqz v2, :cond_1

    .line 33
    .line 34
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    check-cast v2, Ljava/lang/String;

    .line 39
    .line 40
    invoke-virtual {p0}, Ljavax/ws/rs/core/Response;->getMetadata()Ljavax/ws/rs/core/MultivaluedMap;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    invoke-interface {v3, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    check-cast v3, Ljava/util/List;

    .line 49
    .line 50
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 55
    .line 56
    .line 57
    move-result v4

    .line 58
    if-eqz v4, :cond_0

    .line 59
    .line 60
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v4

    .line 64
    invoke-virtual {v0, v2, v4}, Ljavax/ws/rs/core/Response$ResponseBuilder;->header(Ljava/lang/String;Ljava/lang/Object;)Ljavax/ws/rs/core/Response$ResponseBuilder;

    .line 65
    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_1
    return-object v0
.end method

.method public static noContent()Ljavax/ws/rs/core/Response$ResponseBuilder;
    .locals 1

    .line 1
    sget-object v0, Ljavax/ws/rs/core/Response$Status;->NO_CONTENT:Ljavax/ws/rs/core/Response$Status;

    .line 2
    .line 3
    invoke-static {v0}, Ljavax/ws/rs/core/Response;->status(Ljavax/ws/rs/core/Response$Status;)Ljavax/ws/rs/core/Response$ResponseBuilder;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public static notAcceptable(Ljava/util/List;)Ljavax/ws/rs/core/Response$ResponseBuilder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljavax/ws/rs/core/Variant;",
            ">;)",
            "Ljavax/ws/rs/core/Response$ResponseBuilder;"
        }
    .end annotation

    .line 1
    sget-object v0, Ljavax/ws/rs/core/Response$Status;->NOT_ACCEPTABLE:Ljavax/ws/rs/core/Response$Status;

    .line 2
    .line 3
    invoke-static {v0}, Ljavax/ws/rs/core/Response;->status(Ljavax/ws/rs/core/Response$Status;)Ljavax/ws/rs/core/Response$ResponseBuilder;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p0}, Ljavax/ws/rs/core/Response$ResponseBuilder;->variants(Ljava/util/List;)Ljavax/ws/rs/core/Response$ResponseBuilder;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static notModified()Ljavax/ws/rs/core/Response$ResponseBuilder;
    .locals 1

    .line 1
    sget-object v0, Ljavax/ws/rs/core/Response$Status;->NOT_MODIFIED:Ljavax/ws/rs/core/Response$Status;

    invoke-static {v0}, Ljavax/ws/rs/core/Response;->status(Ljavax/ws/rs/core/Response$Status;)Ljavax/ws/rs/core/Response$ResponseBuilder;

    move-result-object v0

    return-object v0
.end method

.method public static notModified(Ljava/lang/String;)Ljavax/ws/rs/core/Response$ResponseBuilder;
    .locals 1

    .line 4
    invoke-static {}, Ljavax/ws/rs/core/Response;->notModified()Ljavax/ws/rs/core/Response$ResponseBuilder;

    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Ljavax/ws/rs/core/Response$ResponseBuilder;->tag(Ljava/lang/String;)Ljavax/ws/rs/core/Response$ResponseBuilder;

    return-object v0
.end method

.method public static notModified(Ljavax/ws/rs/core/EntityTag;)Ljavax/ws/rs/core/Response$ResponseBuilder;
    .locals 1

    .line 2
    invoke-static {}, Ljavax/ws/rs/core/Response;->notModified()Ljavax/ws/rs/core/Response$ResponseBuilder;

    move-result-object v0

    .line 3
    invoke-virtual {v0, p0}, Ljavax/ws/rs/core/Response$ResponseBuilder;->tag(Ljavax/ws/rs/core/EntityTag;)Ljavax/ws/rs/core/Response$ResponseBuilder;

    return-object v0
.end method

.method public static ok()Ljavax/ws/rs/core/Response$ResponseBuilder;
    .locals 1

    .line 1
    sget-object v0, Ljavax/ws/rs/core/Response$Status;->OK:Ljavax/ws/rs/core/Response$Status;

    invoke-static {v0}, Ljavax/ws/rs/core/Response;->status(Ljavax/ws/rs/core/Response$Status;)Ljavax/ws/rs/core/Response$ResponseBuilder;

    move-result-object v0

    return-object v0
.end method

.method public static ok(Ljava/lang/Object;)Ljavax/ws/rs/core/Response$ResponseBuilder;
    .locals 1

    .line 2
    invoke-static {}, Ljavax/ws/rs/core/Response;->ok()Ljavax/ws/rs/core/Response$ResponseBuilder;

    move-result-object v0

    .line 3
    invoke-virtual {v0, p0}, Ljavax/ws/rs/core/Response$ResponseBuilder;->entity(Ljava/lang/Object;)Ljavax/ws/rs/core/Response$ResponseBuilder;

    return-object v0
.end method

.method public static ok(Ljava/lang/Object;Ljava/lang/String;)Ljavax/ws/rs/core/Response$ResponseBuilder;
    .locals 1

    .line 7
    invoke-static {}, Ljavax/ws/rs/core/Response;->ok()Ljavax/ws/rs/core/Response$ResponseBuilder;

    move-result-object v0

    .line 8
    invoke-virtual {v0, p0}, Ljavax/ws/rs/core/Response$ResponseBuilder;->entity(Ljava/lang/Object;)Ljavax/ws/rs/core/Response$ResponseBuilder;

    .line 9
    invoke-virtual {v0, p1}, Ljavax/ws/rs/core/Response$ResponseBuilder;->type(Ljava/lang/String;)Ljavax/ws/rs/core/Response$ResponseBuilder;

    return-object v0
.end method

.method public static ok(Ljava/lang/Object;Ljavax/ws/rs/core/MediaType;)Ljavax/ws/rs/core/Response$ResponseBuilder;
    .locals 1

    .line 4
    invoke-static {}, Ljavax/ws/rs/core/Response;->ok()Ljavax/ws/rs/core/Response$ResponseBuilder;

    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Ljavax/ws/rs/core/Response$ResponseBuilder;->entity(Ljava/lang/Object;)Ljavax/ws/rs/core/Response$ResponseBuilder;

    .line 6
    invoke-virtual {v0, p1}, Ljavax/ws/rs/core/Response$ResponseBuilder;->type(Ljavax/ws/rs/core/MediaType;)Ljavax/ws/rs/core/Response$ResponseBuilder;

    return-object v0
.end method

.method public static ok(Ljava/lang/Object;Ljavax/ws/rs/core/Variant;)Ljavax/ws/rs/core/Response$ResponseBuilder;
    .locals 1

    .line 10
    invoke-static {}, Ljavax/ws/rs/core/Response;->ok()Ljavax/ws/rs/core/Response$ResponseBuilder;

    move-result-object v0

    .line 11
    invoke-virtual {v0, p0}, Ljavax/ws/rs/core/Response$ResponseBuilder;->entity(Ljava/lang/Object;)Ljavax/ws/rs/core/Response$ResponseBuilder;

    .line 12
    invoke-virtual {v0, p1}, Ljavax/ws/rs/core/Response$ResponseBuilder;->variant(Ljavax/ws/rs/core/Variant;)Ljavax/ws/rs/core/Response$ResponseBuilder;

    return-object v0
.end method

.method public static seeOther(Ljava/net/URI;)Ljavax/ws/rs/core/Response$ResponseBuilder;
    .locals 1

    .line 1
    sget-object v0, Ljavax/ws/rs/core/Response$Status;->SEE_OTHER:Ljavax/ws/rs/core/Response$Status;

    .line 2
    .line 3
    invoke-static {v0}, Ljavax/ws/rs/core/Response;->status(Ljavax/ws/rs/core/Response$Status;)Ljavax/ws/rs/core/Response$ResponseBuilder;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p0}, Ljavax/ws/rs/core/Response$ResponseBuilder;->location(Ljava/net/URI;)Ljavax/ws/rs/core/Response$ResponseBuilder;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static serverError()Ljavax/ws/rs/core/Response$ResponseBuilder;
    .locals 1

    .line 1
    sget-object v0, Ljavax/ws/rs/core/Response$Status;->INTERNAL_SERVER_ERROR:Ljavax/ws/rs/core/Response$Status;

    .line 2
    .line 3
    invoke-static {v0}, Ljavax/ws/rs/core/Response;->status(Ljavax/ws/rs/core/Response$Status;)Ljavax/ws/rs/core/Response$ResponseBuilder;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public static status(I)Ljavax/ws/rs/core/Response$ResponseBuilder;
    .locals 1

    .line 4
    invoke-static {}, Ljavax/ws/rs/core/Response$ResponseBuilder;->newInstance()Ljavax/ws/rs/core/Response$ResponseBuilder;

    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Ljavax/ws/rs/core/Response$ResponseBuilder;->status(I)Ljavax/ws/rs/core/Response$ResponseBuilder;

    return-object v0
.end method

.method public static status(Ljavax/ws/rs/core/Response$Status;)Ljavax/ws/rs/core/Response$ResponseBuilder;
    .locals 0

    .line 3
    invoke-static {p0}, Ljavax/ws/rs/core/Response;->status(Ljavax/ws/rs/core/Response$StatusType;)Ljavax/ws/rs/core/Response$ResponseBuilder;

    move-result-object p0

    return-object p0
.end method

.method public static status(Ljavax/ws/rs/core/Response$StatusType;)Ljavax/ws/rs/core/Response$ResponseBuilder;
    .locals 1

    .line 1
    invoke-static {}, Ljavax/ws/rs/core/Response$ResponseBuilder;->newInstance()Ljavax/ws/rs/core/Response$ResponseBuilder;

    move-result-object v0

    .line 2
    invoke-virtual {v0, p0}, Ljavax/ws/rs/core/Response$ResponseBuilder;->status(Ljavax/ws/rs/core/Response$StatusType;)Ljavax/ws/rs/core/Response$ResponseBuilder;

    return-object v0
.end method

.method public static temporaryRedirect(Ljava/net/URI;)Ljavax/ws/rs/core/Response$ResponseBuilder;
    .locals 1

    .line 1
    sget-object v0, Ljavax/ws/rs/core/Response$Status;->TEMPORARY_REDIRECT:Ljavax/ws/rs/core/Response$Status;

    .line 2
    .line 3
    invoke-static {v0}, Ljavax/ws/rs/core/Response;->status(Ljavax/ws/rs/core/Response$Status;)Ljavax/ws/rs/core/Response$ResponseBuilder;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p0}, Ljavax/ws/rs/core/Response$ResponseBuilder;->location(Ljava/net/URI;)Ljavax/ws/rs/core/Response$ResponseBuilder;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method


# virtual methods
.method public abstract getEntity()Ljava/lang/Object;
.end method

.method public abstract getMetadata()Ljavax/ws/rs/core/MultivaluedMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljavax/ws/rs/core/MultivaluedMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end method

.method public abstract getStatus()I
.end method
