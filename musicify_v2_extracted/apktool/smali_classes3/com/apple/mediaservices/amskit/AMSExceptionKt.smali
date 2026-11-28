.class public final Lcom/apple/mediaservices/amskit/AMSExceptionKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\u001a\u0017\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00000\u0001*\u00020\u0000\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u001a\u0019\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0001*\u00020\u0004\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u001a)\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\u0008\u001a\u00020\u00072\u000c\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\u00040\tH\u0080\u0008\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u000c\u0010\r\u0082\u0002\u0007\n\u0005\u0008\u009920\u0001\u00a8\u0006\u000e"
    }
    d2 = {
        "",
        "LFj/i;",
        "causeSequence",
        "(Ljava/lang/Throwable;)LFj/i;",
        "Lcom/apple/mediaservices/amskit/AMSException;",
        "amsErrorsSequence",
        "(Lcom/apple/mediaservices/amskit/AMSException;)LFj/i;",
        "",
        "value",
        "Lkotlin/Function0;",
        "lazyMessage",
        "",
        "amsRequire",
        "(ZLoi/a;)V",
        "AMSKit_fullRelease"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static synthetic a(Ljava/lang/Throwable;)Lcom/apple/mediaservices/amskit/AMSException;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/AMSExceptionKt;->amsErrorsSequence$lambda$0(Ljava/lang/Throwable;)Lcom/apple/mediaservices/amskit/AMSException;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final amsErrorsSequence(Lcom/apple/mediaservices/amskit/AMSException;)LFj/i;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/AMSException;",
            ")",
            "LFj/i<",
            "Lcom/apple/mediaservices/amskit/AMSException;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/AMSExceptionKt;->causeSequence(Ljava/lang/Throwable;)LFj/i;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    new-instance v0, LBc/a;

    .line 11
    .line 12
    const/4 v1, 0x5

    .line 13
    invoke-direct {v0, v1}, LBc/a;-><init>(I)V

    .line 14
    .line 15
    .line 16
    invoke-static {p0, v0}, LFj/t;->H(LFj/i;Loi/l;)LFj/x;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.method private static final amsErrorsSequence$lambda$0(Ljava/lang/Throwable;)Lcom/apple/mediaservices/amskit/AMSException;
    .locals 1

    .line 1
    const-string v0, "e"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p0, Lcom/apple/mediaservices/amskit/AMSException;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    check-cast p0, Lcom/apple/mediaservices/amskit/AMSException;

    .line 11
    .line 12
    return-object p0

    .line 13
    :cond_0
    const/4 p0, 0x0

    .line 14
    return-object p0
.end method

.method public static final amsRequire(ZLoi/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Loi/a<",
            "+",
            "Lcom/apple/mediaservices/amskit/AMSException;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "lazyMessage"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    invoke-interface {p1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    check-cast p0, Ljava/lang/Throwable;

    .line 14
    .line 15
    throw p0
.end method

.method public static final causeSequence(Ljava/lang/Throwable;)LFj/i;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Throwable;",
            ")",
            "LFj/i<",
            "Ljava/lang/Throwable;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSExceptionKt$causeSequence$1;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, p0, v1}, Lcom/apple/mediaservices/amskit/AMSExceptionKt$causeSequence$1;-><init>(Ljava/lang/Throwable;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    new-instance p0, LFj/l;

    .line 13
    .line 14
    invoke-direct {p0, v0}, LFj/l;-><init>(Loi/p;)V

    .line 15
    .line 16
    .line 17
    return-object p0
.end method
