.class public Lcom/apple/mediaservices/amskit/bindings/HTTPCookieProviderImplTask$Completable;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"

# interfaces
.implements Lcom/apple/mediaservices/amskit/bindings/Task$ICompletable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/bindings/HTTPCookieProviderImplTask;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "Completable"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "::AMSCore::CompletableTaskAdaptor<std::shared_ptr<AMSCore::IHTTPCookieProvider>, AMSCore::Error>"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = ""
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

.method public static native make()Lcom/apple/mediaservices/amskit/bindings/HTTPCookieProviderImplTask$Completable;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
    .end annotation
.end method


# virtual methods
.method public native complete(Lcom/apple/mediaservices/amskit/bindings/ExpectedHTTPCookieProviderImpl;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/ExpectedHTTPCookieProviderImpl;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
            value = true
        .end annotation
    .end param
.end method

.method public completeError(Lcom/apple/mediaservices/amskit/bindings/Error;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/ExpectedHTTPCookieProviderImpl;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/ExpectedHTTPCookieProviderImpl;-><init>(Lcom/apple/mediaservices/amskit/bindings/Error;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/HTTPCookieProviderImplTask$Completable;->complete(Lcom/apple/mediaservices/amskit/bindings/ExpectedHTTPCookieProviderImpl;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public native takeTask()Lcom/apple/mediaservices/amskit/bindings/HTTPCookieProviderImplTask;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method
