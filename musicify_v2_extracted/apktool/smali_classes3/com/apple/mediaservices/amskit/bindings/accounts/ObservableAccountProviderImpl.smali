.class public Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderImpl;
.super Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0000\u0008\u0011\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\u0008\u0008\u0001\u0010\u0002\u001a\u00020\u0003H\u0083 \u00a8\u0006\u0008"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderImpl;",
        "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl;",
        "subject",
        "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountChangedSubjectImpl;",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/bindings/accounts/AccountChangedSubjectImpl;)V",
        "allocate",
        "",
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

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "IObservableAccountProvider"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = "::AMSCore"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    include = {
        "AMSKit/Core/Accounts/AccountProvider.hpp"
    }
.end annotation


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/accounts/AccountChangedSubjectImpl;)V
    .locals 1

    .line 1
    const-string v0, "subject"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl;-><init>()V

    .line 7
    .line 8
    .line 9
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderImpl;->allocate(Lcom/apple/mediaservices/amskit/bindings/accounts/AccountChangedSubjectImpl;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method private final native allocate(Lcom/apple/mediaservices/amskit/bindings/accounts/AccountChangedSubjectImpl;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/accounts/AccountChangedSubjectImpl;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "",
                "::std::shared_ptr<AMSCore::IAccountProvider::AccountChangedSubject>"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "::std::make_shared<JavaCPP__0003a_0003aAMSCore_0003a_0003aIObservableAccountProvider>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
    .end annotation
.end method
