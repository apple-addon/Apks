.class public final Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\u00082\u0018\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00050\u0004H\u0000\u00a2\u0006\u0004\u0008\t\u0010\nJ1\u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00050\u00042\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000e\u001a\u00020\u000cH\u0000\u00a2\u0006\u0004\u0008\u000f\u0010\u0010\u00a8\u0006\u0012"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Companion;",
        "",
        "<init>",
        "()V",
        "LFj/i;",
        "Lkotlin/Pair;",
        "",
        "sequence",
        "Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;",
        "fromSequence$AMSKit_fullRelease",
        "(LFj/i;)Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;",
        "fromSequence",
        "Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Iterator;",
        "begin",
        "end",
        "iteratorToSequence$AMSKit_fullRelease",
        "(Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Iterator;Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Iterator;)LFj/i;",
        "iteratorToSequence",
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
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final fromSequence$AMSKit_fullRelease(LFj/i;)Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LFj/i<",
            "Lkotlin/Pair<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;>;)",
            "Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;"
        }
    .end annotation

    .line 1
    const-string p0, "sequence"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;

    .line 7
    .line 8
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-interface {p1}, LFj/i;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Lkotlin/Pair;

    .line 26
    .line 27
    invoke-virtual {v0}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    check-cast v1, Ljava/lang/String;

    .line 32
    .line 33
    invoke-virtual {v0}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    check-cast v0, Ljava/lang/String;

    .line 38
    .line 39
    invoke-virtual {p0, v1, v0}, Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;->emplace(Ljava/lang/String;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    return-object p0
.end method

.method public final iteratorToSequence$AMSKit_fullRelease(Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Iterator;Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Iterator;)LFj/i;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Iterator;",
            "Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Iterator;",
            ")",
            "LFj/i<",
            "Lkotlin/Pair<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation

    .line 1
    const-string p0, "begin"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "end"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance p0, Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Companion$iteratorToSequence$1;

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    invoke-direct {p0, p1, p2, v0}, Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Companion$iteratorToSequence$1;-><init>(Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Iterator;Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Iterator;Lkotlin/coroutines/Continuation;)V

    .line 15
    .line 16
    .line 17
    new-instance p1, LFj/l;

    .line 18
    .line 19
    invoke-direct {p1, p0}, LFj/l;-><init>(Loi/p;)V

    .line 20
    .line 21
    .line 22
    return-object p1
.end method
