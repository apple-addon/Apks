.class Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/mediaservices/amskit/bindings/NativeCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask;->fromContinuation(Lkotlin/coroutines/Continuation;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask;

.field final synthetic val$continuation:Lkotlin/coroutines/Continuation;

.field final synthetic val$self:Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask;

.field final synthetic val$taskCallbackAdaptor:Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask$TaskCallbackAdaptor;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask;Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask$TaskCallbackAdaptor;Lkotlin/coroutines/Continuation;Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask$1;->this$0:Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask$1;->val$taskCallbackAdaptor:Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask$TaskCallbackAdaptor;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask$1;->val$continuation:Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask$1;->val$self:Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask;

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
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask$1;->val$taskCallbackAdaptor:Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask$TaskCallbackAdaptor;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask$TaskCallbackAdaptor;->get()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask$1;->val$continuation:Lkotlin/coroutines/Continuation;

    .line 7
    .line 8
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    .line 10
    invoke-interface {v0, v1}, Lkotlin/coroutines/Continuation;->resumeWith(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask$1;->val$taskCallbackAdaptor:Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask$TaskCallbackAdaptor;

    .line 14
    .line 15
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/Pointer;->close()V

    .line 16
    .line 17
    .line 18
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask$1;->val$self:Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask;

    .line 19
    .line 20
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/Pointer;->close()V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :catchall_0
    move-exception v0

    .line 25
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask$1;->val$taskCallbackAdaptor:Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask$TaskCallbackAdaptor;

    .line 26
    .line 27
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/Pointer;->close()V

    .line 28
    .line 29
    .line 30
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask$1;->val$self:Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask;

    .line 31
    .line 32
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/Pointer;->close()V

    .line 33
    .line 34
    .line 35
    throw v0
.end method
