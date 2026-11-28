.class public Lcom/auraudio/subsonicapi/response/StreamResponse;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public apiError:Lcom/auraudio/subsonicapi/SubsonicError;

.field public responseHttpCode:I

.field public stream:Ljava/io/InputStream;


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


# virtual methods
.method public hasError()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/subsonicapi/response/StreamResponse;->apiError:Lcom/auraudio/subsonicapi/SubsonicError;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget v0, p0, Lcom/auraudio/subsonicapi/response/StreamResponse;->responseHttpCode:I

    .line 6
    .line 7
    const/16 v1, 0xc8

    .line 8
    .line 9
    if-lt v0, v1, :cond_1

    .line 10
    .line 11
    const/16 v1, 0x12c

    .line 12
    .line 13
    if-le v0, v1, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    goto :goto_1

    .line 18
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 19
    :goto_1
    return v0
.end method
