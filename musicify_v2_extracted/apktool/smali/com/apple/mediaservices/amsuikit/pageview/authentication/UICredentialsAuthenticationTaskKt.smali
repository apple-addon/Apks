.class public final Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTaskKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0004\u001a\u0019\u0010\u0003\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u001a\u0019\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u0001*\u00020\u0000H\u0002\u00a2\u0006\u0004\u0008\u0006\u0010\u0004\"\u0014\u0010\u0008\u001a\u00020\u00078\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0008\u0010\t\"\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\n\u0010\t\u00a8\u0006\u000b"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/AMSException;",
        "LFj/i;",
        "Lgk/y;",
        "userInfoSequence",
        "(Lcom/apple/mediaservices/amskit/AMSException;)LFj/i;",
        "",
        "httpCodeSequence",
        "",
        "TAG",
        "Ljava/lang/String;",
        "CONTINUATION_KEY_TOKEN",
        "AMSUIKit_release"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static final CONTINUATION_KEY_TOKEN:Ljava/lang/String; = "com.apple.gs.ck"

.field private static final TAG:Ljava/lang/String; = "IdMSAuthenticationTask"


# direct methods
.method public static synthetic a(Lgk/y;)Ljava/lang/Integer;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTaskKt;->httpCodeSequence$lambda$2(Lgk/y;)Ljava/lang/Integer;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$httpCodeSequence(Lcom/apple/mediaservices/amskit/AMSException;)LFj/i;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTaskKt;->httpCodeSequence(Lcom/apple/mediaservices/amskit/AMSException;)LFj/i;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Lcom/apple/mediaservices/amskit/AMSException;)Lgk/y;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTaskKt;->userInfoSequence$lambda$1(Lcom/apple/mediaservices/amskit/AMSException;)Lgk/y;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final httpCodeSequence(Lcom/apple/mediaservices/amskit/AMSException;)LFj/i;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/AMSException;",
            ")",
            "LFj/i<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTaskKt;->userInfoSequence(Lcom/apple/mediaservices/amskit/AMSException;)LFj/i;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    new-instance v0, LI/V0;

    .line 6
    .line 7
    const/4 v1, 0x6

    .line 8
    invoke-direct {v0, v1}, LI/V0;-><init>(I)V

    .line 9
    .line 10
    .line 11
    invoke-static {p0, v0}, LFj/t;->I(LFj/i;Loi/l;)LFj/e;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method private static final httpCodeSequence$lambda$2(Lgk/y;)Ljava/lang/Integer;
    .locals 3

    .line 1
    const-string v0, "httpCode"

    .line 2
    .line 3
    const-string v1, "userInfo"

    .line 4
    .line 5
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    :try_start_0
    invoke-virtual {p0, v0}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    check-cast v2, Lgk/l;

    .line 14
    .line 15
    if-nez v2, :cond_0

    .line 16
    .line 17
    return-object v1

    .line 18
    :cond_0
    invoke-virtual {p0, v0}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    check-cast p0, Lgk/l;

    .line 23
    .line 24
    if-eqz p0, :cond_1

    .line 25
    .line 26
    invoke-static {p0}, Lgk/m;->l(Lgk/l;)Lgk/B;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    invoke-static {p0}, Lgk/m;->h(Lgk/B;)I

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 35
    .line 36
    .line 37
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 38
    return-object p0

    .line 39
    :catch_0
    :cond_1
    return-object v1
.end method

.method private static final userInfoSequence(Lcom/apple/mediaservices/amskit/AMSException;)LFj/i;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/AMSException;",
            ")",
            "LFj/i<",
            "Lgk/y;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/AMSExceptionKt;->amsErrorsSequence(Lcom/apple/mediaservices/amskit/AMSException;)LFj/i;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    new-instance v0, LI/U0;

    .line 6
    .line 7
    const/4 v1, 0x7

    .line 8
    invoke-direct {v0, v1}, LI/U0;-><init>(I)V

    .line 9
    .line 10
    .line 11
    invoke-static {p0, v0}, LFj/t;->I(LFj/i;Loi/l;)LFj/e;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method private static final userInfoSequence$lambda$1(Lcom/apple/mediaservices/amskit/AMSException;)Lgk/y;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_0

    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/AMSException;->userInfo:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 5
    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    invoke-static {p0, v0, v1, v0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;->toJson$default(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Ljava/util/EnumSet;ILjava/lang/Object;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    sget-object v1, Lgk/c;->d:Lgk/c$a;

    .line 16
    .line 17
    invoke-virtual {v1, p0}, Lgk/c;->e(Ljava/lang/String;)Lgk/l;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    if-eqz p0, :cond_0

    .line 22
    .line 23
    invoke-static {p0}, Lgk/m;->k(Lgk/l;)Lgk/y;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    return-object p0

    .line 28
    :cond_0
    return-object v0
.end method
