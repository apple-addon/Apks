.class public final Lcom/apple/mediaservices/amskit/bindings/utils/PointerExtKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a%\u0010\u0003\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0002\"\n\u0008\u0000\u0010\u0001*\u0004\u0018\u00010\u0000*\u00028\u0000H\u0000\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u00a8\u0006\u0005"
    }
    d2 = {
        "Lorg/bytedeco/javacpp/Pointer;",
        "T",
        "LFj/i;",
        "fromPointerVector",
        "(Lorg/bytedeco/javacpp/Pointer;)LFj/i;",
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
.method public static synthetic a(Lorg/bytedeco/javacpp/Pointer;J)Lorg/bytedeco/javacpp/Pointer;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/utils/PointerExtKt;->fromPointerVector$lambda$0(Lorg/bytedeco/javacpp/Pointer;J)Lorg/bytedeco/javacpp/Pointer;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final fromPointerVector(Lorg/bytedeco/javacpp/Pointer;)LFj/i;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lorg/bytedeco/javacpp/Pointer;",
            ">(TT;)",
            "LFj/i<",
            "TT;>;"
        }
    .end annotation

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    sget-object p0, LFj/d;->a:LFj/d;

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/Pointer;->limit()J

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    invoke-static {v0, v1}, Lui/j;->o(J)Lui/i;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-static {v0}, Lbi/v;->Q(Ljava/lang/Iterable;)Lbi/u;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    new-instance v1, LAc/a;

    .line 19
    .line 20
    const/4 v2, 0x0

    .line 21
    invoke-direct {v1, p0, v2}, LAc/a;-><init>(Ljava/lang/Object;I)V

    .line 22
    .line 23
    .line 24
    invoke-static {v0, v1}, LFj/t;->H(LFj/i;Loi/l;)LFj/x;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0
.end method

.method private static final fromPointerVector$lambda$0(Lorg/bytedeco/javacpp/Pointer;J)Lorg/bytedeco/javacpp/Pointer;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/Pointer;->position(J)Lorg/bytedeco/javacpp/Pointer;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
