.class public Lcom/apple/mediaservices/amskit/bindings/AppIntegrityDataOptionalTask;
.super Lcom/apple/mediaservices/amskit/bindings/Task;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/bindings/AppIntegrityDataOptionalTask$TaskCallbackAdaptor;,
        Lcom/apple/mediaservices/amskit/bindings/AppIntegrityDataOptionalTask$Completable;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/apple/mediaservices/amskit/bindings/Task<",
        "Lcom/apple/mediaservices/amskit/bindings/AppIntegrityDataOptional;",
        ">;"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "AMSCore::Task<std::optional<AMSCore::IExternalAppIntegrityProvider::AppIntegrityData>, AMSCore::Error>"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    include = {
        "AMSKit/Android/library/src/main/cpp/TaskAdaptor.hpp",
        "AMSKit/Android/library/src/main/cpp/CompletableTaskAdaptor.hpp"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Properties;
    inherit = {
        Lcom/apple/mediaservices/amskit/bindings/NativeLibraryConfig;
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/Task;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public fromContinuation(Lkotlin/coroutines/Continuation;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/NativeExpected<",
            "Lcom/apple/mediaservices/amskit/bindings/AppIntegrityDataOptional;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/AppIntegrityDataOptionalTask$TaskCallbackAdaptor;->make()Lcom/apple/mediaservices/amskit/bindings/AppIntegrityDataOptionalTask$TaskCallbackAdaptor;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/apple/mediaservices/amskit/bindings/AppIntegrityDataOptionalTask$1;

    .line 6
    .line 7
    invoke-direct {v1, p0, p1, v0, p0}, Lcom/apple/mediaservices/amskit/bindings/AppIntegrityDataOptionalTask$1;-><init>(Lcom/apple/mediaservices/amskit/bindings/AppIntegrityDataOptionalTask;Lkotlin/coroutines/Continuation;Lcom/apple/mediaservices/amskit/bindings/AppIntegrityDataOptionalTask$TaskCallbackAdaptor;Lcom/apple/mediaservices/amskit/bindings/AppIntegrityDataOptionalTask;)V

    .line 8
    .line 9
    .line 10
    const-class p1, Lcom/apple/mediaservices/amskit/bindings/NativeCallback;

    .line 11
    .line 12
    invoke-virtual {v0, v1, p1, p0}, Lcom/apple/mediaservices/amskit/bindings/AppIntegrityDataOptionalTask$TaskCallbackAdaptor;->then(Lcom/apple/mediaservices/amskit/bindings/NativeCallback;Ljava/lang/Class;Lcom/apple/mediaservices/amskit/bindings/AppIntegrityDataOptionalTask;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
