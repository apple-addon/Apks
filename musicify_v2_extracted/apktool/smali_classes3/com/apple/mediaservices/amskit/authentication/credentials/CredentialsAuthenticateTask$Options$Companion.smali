.class public final Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$Options$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$Options;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J?\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00082\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000c0\nH\u0086\u0008\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u000f\u0010\u0010\u0082\u0002\u0007\n\u0005\u0008\u009920\u0001\u00a8\u0006\u0011"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$Options$Companion;",
        "",
        "<init>",
        "()V",
        "Lcom/apple/mediaservices/amskit/idms/IdMSBagService;",
        "idMSBagService",
        "Lcom/apple/mediaservices/amskit/bag/BagService;",
        "bagService",
        "",
        "debugReason",
        "Lkotlin/Function1;",
        "Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$OptionsBuilder;",
        "",
        "block",
        "Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$Options;",
        "build",
        "(Lcom/apple/mediaservices/amskit/idms/IdMSBagService;Lcom/apple/mediaservices/amskit/bag/BagService;Ljava/lang/String;Loi/l;)Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$Options;",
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


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$Options$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final build(Lcom/apple/mediaservices/amskit/idms/IdMSBagService;Lcom/apple/mediaservices/amskit/bag/BagService;Ljava/lang/String;Loi/l;)Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$Options;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/idms/IdMSBagService;",
            "Lcom/apple/mediaservices/amskit/bag/BagService;",
            "Ljava/lang/String;",
            "Loi/l<",
            "-",
            "Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$OptionsBuilder;",
            "Lkotlin/Unit;",
            ">;)",
            "Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$Options;"
        }
    .end annotation

    .line 1
    const-string p0, "idMSBagService"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "bagService"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p0, "debugReason"

    .line 12
    .line 13
    invoke-static {p3, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string p0, "block"

    .line 17
    .line 18
    invoke-static {p4, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    new-instance p0, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$OptionsBuilder;

    .line 22
    .line 23
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$OptionsBuilder;-><init>(Lcom/apple/mediaservices/amskit/idms/IdMSBagService;Lcom/apple/mediaservices/amskit/bag/BagService;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-interface {p4, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$OptionsBuilder;->build()Lcom/apple/mediaservices/amskit/authentication/credentials/CredentialsAuthenticateTask$Options;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0
.end method
