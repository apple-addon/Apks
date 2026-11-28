.class public Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask$Completable;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"

# interfaces
.implements Lcom/apple/mediaservices/amskit/bindings/GuaranteedTask$ICompletable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "Completable"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "::AMSCore::CompletableTaskAdaptor<void, void>"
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

.method public static native make()Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask$Completable;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
    .end annotation
.end method


# virtual methods
.method public native complete()V
.end method

.method public native takeTask()Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method
