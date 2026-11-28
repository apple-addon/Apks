.class public final Lcom/apple/mediaservices/amskit/authentication/basic/CommerceAuthenticateTask$Options$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/authentication/basic/CommerceAuthenticateTask$Options;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J7\u0010\r\u001a\u00020\u000c2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0008H\u0086\u0008\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\r\u0010\u000e\u0082\u0002\u0007\n\u0005\u0008\u009920\u0001\u00a8\u0006\u000f"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/authentication/basic/CommerceAuthenticateTask$Options$Companion;",
        "",
        "<init>",
        "()V",
        "Lcom/apple/mediaservices/amskit/bag/BagService;",
        "bagService",
        "",
        "debugReason",
        "Lkotlin/Function1;",
        "Lcom/apple/mediaservices/amskit/authentication/basic/CommerceAuthenticateTask$OptionsBuilder;",
        "",
        "block",
        "Lcom/apple/mediaservices/amskit/authentication/basic/CommerceAuthenticateTask$Options;",
        "build",
        "(Lcom/apple/mediaservices/amskit/bag/BagService;Ljava/lang/String;Loi/l;)Lcom/apple/mediaservices/amskit/authentication/basic/CommerceAuthenticateTask$Options;",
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
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/authentication/basic/CommerceAuthenticateTask$Options$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final build(Lcom/apple/mediaservices/amskit/bag/BagService;Ljava/lang/String;Loi/l;)Lcom/apple/mediaservices/amskit/authentication/basic/CommerceAuthenticateTask$Options;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/bag/BagService;",
            "Ljava/lang/String;",
            "Loi/l<",
            "-",
            "Lcom/apple/mediaservices/amskit/authentication/basic/CommerceAuthenticateTask$OptionsBuilder;",
            "Lkotlin/Unit;",
            ">;)",
            "Lcom/apple/mediaservices/amskit/authentication/basic/CommerceAuthenticateTask$Options;"
        }
    .end annotation

    .line 1
    const-string p0, "bagService"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "debugReason"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p0, "block"

    .line 12
    .line 13
    invoke-static {p3, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    new-instance p0, Lcom/apple/mediaservices/amskit/authentication/basic/CommerceAuthenticateTask$OptionsBuilder;

    .line 17
    .line 18
    invoke-direct {p0, p1, p2}, Lcom/apple/mediaservices/amskit/authentication/basic/CommerceAuthenticateTask$OptionsBuilder;-><init>(Lcom/apple/mediaservices/amskit/bag/BagService;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-interface {p3, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/authentication/basic/CommerceAuthenticateTask$OptionsBuilder;->build()Lcom/apple/mediaservices/amskit/authentication/basic/CommerceAuthenticateTask$Options;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0
.end method
