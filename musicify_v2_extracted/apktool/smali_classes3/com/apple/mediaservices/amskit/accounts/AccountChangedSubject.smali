.class public final Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/mediaservices/amskit/Subject;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject$AccountChangedEvent;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/apple/mediaservices/amskit/Subject<",
        "Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject$AccountChangedEvent;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0011B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0015\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\u00020\tH\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bR\u001a\u0010\r\u001a\u00020\u000c8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\r\u0010\u000e\u001a\u0004\u0008\u000f\u0010\u0010\u00a8\u0006\u0012"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;",
        "Lcom/apple/mediaservices/amskit/Subject;",
        "Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject$AccountChangedEvent;",
        "<init>",
        "()V",
        "data",
        "",
        "notify",
        "(Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject$AccountChangedEvent;)V",
        "LQj/g;",
        "observe",
        "()LQj/g;",
        "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountChangedSubjectImpl;",
        "accountChangedSubjectImpl",
        "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountChangedSubjectImpl;",
        "getAccountChangedSubjectImpl$AMSKit_fullRelease",
        "()Lcom/apple/mediaservices/amskit/bindings/accounts/AccountChangedSubjectImpl;",
        "AccountChangedEvent",
        "AMSKit_fullRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final accountChangedSubjectImpl:Lcom/apple/mediaservices/amskit/bindings/accounts/AccountChangedSubjectImpl;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountChangedSubjectImpl;

    .line 5
    .line 6
    invoke-direct {v0}, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountChangedSubjectImpl;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;->accountChangedSubjectImpl:Lcom/apple/mediaservices/amskit/bindings/accounts/AccountChangedSubjectImpl;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final getAccountChangedSubjectImpl$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/accounts/AccountChangedSubjectImpl;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;->accountChangedSubjectImpl:Lcom/apple/mediaservices/amskit/bindings/accounts/AccountChangedSubjectImpl;

    .line 2
    .line 3
    return-object p0
.end method

.method public notify(Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject$AccountChangedEvent;)V
    .locals 3

    const-string v0, "data"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject$AccountChangedEvent;->component1()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject$AccountChangedEvent;->component2()Lcom/apple/mediaservices/amskit/accounts/AccountChangedMetadata;

    move-result-object p1

    .line 3
    new-instance v1, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl$AccountChangedMetadata;

    invoke-direct {v1}, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl$AccountChangedMetadata;-><init>()V

    .line 4
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/accounts/AccountChangedMetadata;->getType()Lcom/apple/mediaservices/amskit/accounts/AccountChangedMetadata$Type;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    invoke-virtual {v1, v2}, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl$AccountChangedMetadata;->type(I)V

    .line 5
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/accounts/AccountChangedMetadata;->getIdentity()Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;

    move-result-object p1

    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;->getNative$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;

    move-result-object p1

    invoke-virtual {v1, p1}, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl$AccountChangedMetadata;->identity(Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;)V

    .line 6
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;->accountChangedSubjectImpl:Lcom/apple/mediaservices/amskit/bindings/accounts/AccountChangedSubjectImpl;

    invoke-virtual {p0, v0, v1}, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountChangedSubjectImpl;->notify(Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl$AccountChangedMetadata;)V

    return-void
.end method

.method public bridge synthetic notify(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject$AccountChangedEvent;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;->notify(Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject$AccountChangedEvent;)V

    return-void
.end method

.method public observe()LQj/g;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/g<",
            "Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject$AccountChangedEvent;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject$observe$$inlined$observeAsFlow$1;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1, p0}, Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject$observe$$inlined$observeAsFlow$1;-><init>(Lkotlin/coroutines/Continuation;Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;)V

    .line 5
    .line 6
    .line 7
    invoke-static {v0}, Lcom/apple/android/music/library3/Q0;->h(Loi/p;)LQj/b;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method
