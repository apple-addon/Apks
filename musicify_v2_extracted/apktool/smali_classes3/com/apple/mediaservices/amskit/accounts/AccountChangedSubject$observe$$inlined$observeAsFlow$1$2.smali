.class public final Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject$observe$$inlined$observeAsFlow$1$2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject$observe$$inlined$observeAsFlow$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/a<",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $cb:Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject$observe$$inlined$observeAsFlow$1$1;

.field final synthetic $token:Lcom/apple/mediaservices/amskit/bindings/accounts/ObserverToken;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/accounts/ObserverToken;Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject$observe$$inlined$observeAsFlow$1$1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject$observe$$inlined$observeAsFlow$1$2;->$token:Lcom/apple/mediaservices/amskit/bindings/accounts/ObserverToken;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject$observe$$inlined$observeAsFlow$1$2;->$cb:Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject$observe$$inlined$observeAsFlow$1$1;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject$observe$$inlined$observeAsFlow$1$2;->invoke()V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke()V
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject$observe$$inlined$observeAsFlow$1$2;->$token:Lcom/apple/mediaservices/amskit/bindings/accounts/ObserverToken;

    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/accounts/ObserverToken;->reset()V

    .line 3
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject$observe$$inlined$observeAsFlow$1$2;->$token:Lcom/apple/mediaservices/amskit/bindings/accounts/ObserverToken;

    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/accounts/ObserverToken;->close()V

    .line 4
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject$observe$$inlined$observeAsFlow$1$2;->$cb:Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject$observe$$inlined$observeAsFlow$1$1;

    invoke-virtual {p0}, Lorg/bytedeco/javacpp/Pointer;->close()V

    return-void
.end method
