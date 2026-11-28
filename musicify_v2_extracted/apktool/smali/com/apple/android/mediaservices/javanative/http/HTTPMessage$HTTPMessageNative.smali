.class public Lcom/apple/android/mediaservices/javanative/http/HTTPMessage$HTTPMessageNative;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/mediaservices/javanative/http/HTTPMessage;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "HTTPMessageNative"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "HTTPMessage"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public getBody()Ljava/lang/String;
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/mediaservices/javanative/http/HTTPMessage$HTTPMessageNative;->getBodyPtr()Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;->getLength()J

    .line 18
    .line 19
    .line 20
    move-result-wide v0

    .line 21
    const-wide/16 v2, 0x0

    .line 22
    .line 23
    cmp-long v0, v0, v2

    .line 24
    .line 25
    if-lez v0, :cond_0

    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-virtual {p0}, Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0

    .line 36
    :cond_0
    const-string p0, ""

    .line 37
    .line 38
    return-object p0
.end method

.method public native getBodyCFData()Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDataRPtr;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "bodyCFData"
        }
    .end annotation
.end method

.method public native getBodyData()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "bodyData"
        }
    .end annotation
.end method

.method public native getBodyPtr()Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "body"
        }
    .end annotation
.end method

.method public native getBodySize()J
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "bodySize"
        }
    .end annotation
.end method

.method public native getHeaders()Lcom/apple/android/mediaservices/javanative/http/HTTPMessage$Headers;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "headers"
        }
    .end annotation
.end method

.method public native getMethod()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "method"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
    .end annotation
.end method

.method public native getURL()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "URL"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
    .end annotation
.end method

.method public native responseWithStatus(I)Lcom/apple/android/mediaservices/javanative/http/HTTPResponse$HTTPResponsePtr;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native setBody(Ljava/lang/String;)V
    .param p1    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
.end method

.method public native setBodyData(Lorg/bytedeco/javacpp/BytePointer;J)V
    .param p1    # Lorg/bytedeco/javacpp/BytePointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                " char*"
            }
        .end annotation
    .end param
    .param p2    # J
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "size_t"
            }
        .end annotation
    .end param
.end method

.method public native setHeader(Ljava/lang/String;Ljava/lang/String;)V
    .param p1    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
.end method

.method public native setHeaders(Lcom/apple/android/mediaservices/javanative/http/HTTPMessage$Headers;)V
    .param p1    # Lcom/apple/android/mediaservices/javanative/http/HTTPMessage$Headers;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
.end method

.method public native setMethod(Ljava/lang/String;)V
    .param p1    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
.end method

.method public native setURL(Ljava/lang/String;)V
    .param p1    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
.end method
