.class public Lcom/apple/mediaservices/amskit/bindings/IWebSnapshotViewTask;
.super Lcom/apple/mediaservices/amskit/bindings/Task;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/bindings/IWebSnapshotViewTask$TaskCallbackAdaptor;,
        Lcom/apple/mediaservices/amskit/bindings/IWebSnapshotViewTask$Completable;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/apple/mediaservices/amskit/bindings/Task<",
        "Lcom/apple/mediaservices/amskit/bindings/IWebSnapshotView;",
        ">;"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "AMSCore::Task<std::shared_ptr<AMSCore::IWebSnapshotView>, AMSCore::Error>"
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
            "Lcom/apple/mediaservices/amskit/bindings/IWebSnapshotView;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/IWebSnapshotViewTask$TaskCallbackAdaptor;->make()Lcom/apple/mediaservices/amskit/bindings/IWebSnapshotViewTask$TaskCallbackAdaptor;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/apple/mediaservices/amskit/bindings/IWebSnapshotViewTask$1;

    .line 6
    .line 7
    invoke-direct {v1, p0, p1, v0, p0}, Lcom/apple/mediaservices/amskit/bindings/IWebSnapshotViewTask$1;-><init>(Lcom/apple/mediaservices/amskit/bindings/IWebSnapshotViewTask;Lkotlin/coroutines/Continuation;Lcom/apple/mediaservices/amskit/bindings/IWebSnapshotViewTask$TaskCallbackAdaptor;Lcom/apple/mediaservices/amskit/bindings/IWebSnapshotViewTask;)V

    .line 8
    .line 9
    .line 10
    const-class p1, Lcom/apple/mediaservices/amskit/bindings/NativeCallback;

    .line 11
    .line 12
    invoke-virtual {v0, v1, p1, p0}, Lcom/apple/mediaservices/amskit/bindings/IWebSnapshotViewTask$TaskCallbackAdaptor;->then(Lcom/apple/mediaservices/amskit/bindings/NativeCallback;Ljava/lang/Class;Lcom/apple/mediaservices/amskit/bindings/IWebSnapshotViewTask;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
