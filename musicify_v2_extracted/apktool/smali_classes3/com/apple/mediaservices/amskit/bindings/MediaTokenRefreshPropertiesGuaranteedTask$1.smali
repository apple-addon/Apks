.class Lcom/apple/mediaservices/amskit/bindings/MediaTokenRefreshPropertiesGuaranteedTask$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/mediaservices/amskit/bindings/NativeCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amskit/bindings/MediaTokenRefreshPropertiesGuaranteedTask;->fromContinuation(Lkotlin/coroutines/Continuation;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/mediaservices/amskit/bindings/MediaTokenRefreshPropertiesGuaranteedTask;

.field final synthetic val$continuation:Lkotlin/coroutines/Continuation;

.field final synthetic val$self:Lcom/apple/mediaservices/amskit/bindings/MediaTokenRefreshPropertiesGuaranteedTask;

.field final synthetic val$taskCallbackAdaptor:Lcom/apple/mediaservices/amskit/bindings/MediaTokenRefreshPropertiesGuaranteedTask$TaskCallbackAdaptor;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/MediaTokenRefreshPropertiesGuaranteedTask;Lkotlin/coroutines/Continuation;Lcom/apple/mediaservices/amskit/bindings/MediaTokenRefreshPropertiesGuaranteedTask$TaskCallbackAdaptor;Lcom/apple/mediaservices/amskit/bindings/MediaTokenRefreshPropertiesGuaranteedTask;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/bindings/MediaTokenRefreshPropertiesGuaranteedTask$1;->this$0:Lcom/apple/mediaservices/amskit/bindings/MediaTokenRefreshPropertiesGuaranteedTask;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amskit/bindings/MediaTokenRefreshPropertiesGuaranteedTask$1;->val$continuation:Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/mediaservices/amskit/bindings/MediaTokenRefreshPropertiesGuaranteedTask$1;->val$taskCallbackAdaptor:Lcom/apple/mediaservices/amskit/bindings/MediaTokenRefreshPropertiesGuaranteedTask$TaskCallbackAdaptor;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/mediaservices/amskit/bindings/MediaTokenRefreshPropertiesGuaranteedTask$1;->val$self:Lcom/apple/mediaservices/amskit/bindings/MediaTokenRefreshPropertiesGuaranteedTask;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public call()V
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/bindings/MediaTokenRefreshPropertiesGuaranteedTask$1;->val$continuation:Lkotlin/coroutines/Continuation;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/bindings/MediaTokenRefreshPropertiesGuaranteedTask$1;->val$taskCallbackAdaptor:Lcom/apple/mediaservices/amskit/bindings/MediaTokenRefreshPropertiesGuaranteedTask$TaskCallbackAdaptor;

    .line 4
    .line 5
    invoke-virtual {v1}, Lcom/apple/mediaservices/amskit/bindings/MediaTokenRefreshPropertiesGuaranteedTask$TaskCallbackAdaptor;->get()Lcom/apple/mediaservices/amskit/bindings/MediaTokenRefreshProperties;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-interface {v0, v1}, Lkotlin/coroutines/Continuation;->resumeWith(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/bindings/MediaTokenRefreshPropertiesGuaranteedTask$1;->val$taskCallbackAdaptor:Lcom/apple/mediaservices/amskit/bindings/MediaTokenRefreshPropertiesGuaranteedTask$TaskCallbackAdaptor;

    .line 13
    .line 14
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/Pointer;->close()V

    .line 15
    .line 16
    .line 17
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bindings/MediaTokenRefreshPropertiesGuaranteedTask$1;->val$self:Lcom/apple/mediaservices/amskit/bindings/MediaTokenRefreshPropertiesGuaranteedTask;

    .line 18
    .line 19
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/Pointer;->close()V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :catchall_0
    move-exception v0

    .line 24
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/bindings/MediaTokenRefreshPropertiesGuaranteedTask$1;->val$taskCallbackAdaptor:Lcom/apple/mediaservices/amskit/bindings/MediaTokenRefreshPropertiesGuaranteedTask$TaskCallbackAdaptor;

    .line 25
    .line 26
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/Pointer;->close()V

    .line 27
    .line 28
    .line 29
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bindings/MediaTokenRefreshPropertiesGuaranteedTask$1;->val$self:Lcom/apple/mediaservices/amskit/bindings/MediaTokenRefreshPropertiesGuaranteedTask;

    .line 30
    .line 31
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/Pointer;->close()V

    .line 32
    .line 33
    .line 34
    throw v0
.end method
