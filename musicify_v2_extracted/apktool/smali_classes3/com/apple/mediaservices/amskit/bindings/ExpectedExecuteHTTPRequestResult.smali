.class public Lcom/apple/mediaservices/amskit/bindings/ExpectedExecuteHTTPRequestResult;
.super Lcom/apple/mediaservices/amskit/bindings/NativeExpected;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/apple/mediaservices/amskit/bindings/NativeExpected<",
        "Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Result;",
        ">;"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "AMSCore::Expected<AMSCore::ExecuteHTTPRequestTask::Result, AMSCore::HTTPError>"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/NoOffset;
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Properties;
    inherit = {
        Lcom/apple/mediaservices/amskit/bindings/NativeLibraryConfig;
    }
.end annotation


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/Error;)V
    .locals 0

    .line 3
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/NativeExpected;-><init>()V

    .line 4
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/ExpectedExecuteHTTPRequestResult;->allocate(Lcom/apple/mediaservices/amskit/bindings/Error;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Result;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/NativeExpected;-><init>()V

    .line 2
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/ExpectedExecuteHTTPRequestResult;->allocate(Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Result;)V

    return-void
.end method

.method private native allocate(Lcom/apple/mediaservices/amskit/bindings/Error;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/Error;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
            value = true
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "AMSCore::createSharedExpectedError<AMSCore::ExecuteHTTPRequestTask::Result, AMSCore::HTTPError>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
    .end annotation
.end method

.method private native allocate(Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Result;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Result;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
            value = true
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "AMSCore::createSharedExpected<AMSCore::ExecuteHTTPRequestTask::Result, AMSCore::HTTPError>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
    .end annotation
.end method

.method public static native takeValue(Lcom/apple/mediaservices/amskit/bindings/ExpectedExecuteHTTPRequestResult;)Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Result;
    .param p0    # Lcom/apple/mediaservices/amskit/bindings/ExpectedExecuteHTTPRequestResult;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
            value = true
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "AMSCore::moveValue<AMSCore::ExecuteHTTPRequestTask::Result, AMSCore::HTTPError>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = ""
    .end annotation
.end method


# virtual methods
.method public bridge synthetic error()Lcom/apple/mediaservices/amskit/bindings/Error;
    .locals 0
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/ExpectedExecuteHTTPRequestResult;->error()Lcom/apple/mediaservices/amskit/bindings/HTTPError;

    move-result-object p0

    return-object p0
.end method

.method public native error()Lcom/apple/mediaservices/amskit/bindings/HTTPError;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native hasValue()Z
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "has_value"
        }
    .end annotation
.end method

.method public value()Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Result;
    .locals 0

    .line 2
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/ExpectedExecuteHTTPRequestResult;->takeValue(Lcom/apple/mediaservices/amskit/bindings/ExpectedExecuteHTTPRequestResult;)Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Result;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic value()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/ExpectedExecuteHTTPRequestResult;->value()Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Result;

    move-result-object p0

    return-object p0
.end method
