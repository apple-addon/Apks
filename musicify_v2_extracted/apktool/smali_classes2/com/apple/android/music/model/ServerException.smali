.class public Lcom/apple/android/music/model/ServerException;
.super Ljava/lang/RuntimeException;
.source "MusicApp"


# static fields
.field private static final serialVersionUID:J = 0x1L


# instance fields
.field private errorCode:I

.field private errorResponse:Lcom/apple/android/music/model/BaseResponse;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    return-void
.end method

.method public constructor <init>(ILjava/lang/String;)V
    .locals 0

    .line 3
    invoke-direct {p0, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 4
    iput p1, p0, Lcom/apple/android/music/model/ServerException;->errorCode:I

    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/model/BaseResponse;)V
    .locals 1

    .line 5
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseResponse;->getErrorMessage()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 6
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseResponse;->getErrorNumber()I

    move-result v0

    iput v0, p0, Lcom/apple/android/music/model/ServerException;->errorCode:I

    if-nez v0, :cond_0

    .line 7
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseResponse;->getCode()Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseResponse;->getCode()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    iput v0, p0, Lcom/apple/android/music/model/ServerException;->errorCode:I

    .line 9
    :cond_0
    iput-object p1, p0, Lcom/apple/android/music/model/ServerException;->errorResponse:Lcom/apple/android/music/model/BaseResponse;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/Throwable;)V
    .locals 0

    .line 10
    invoke-direct {p0, p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/Throwable;)V
    .locals 1

    if-nez p1, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    .line 11
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    move-result-object v0

    :goto_0
    invoke-direct {p0, v0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method


# virtual methods
.method public getErrorCode()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/model/ServerException;->errorCode:I

    .line 2
    .line 3
    return p0
.end method

.method public getErrorResponse()Lcom/apple/android/music/model/BaseResponse;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/ServerException;->errorResponse:Lcom/apple/android/music/model/BaseResponse;

    .line 2
    .line 3
    return-object p0
.end method

.method public setErrorResponse(Lcom/apple/android/music/model/BaseResponse;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/ServerException;->errorResponse:Lcom/apple/android/music/model/BaseResponse;

    .line 2
    .line 3
    return-void
.end method
