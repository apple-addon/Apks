.class public final Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lcom/apple/mediaservices/amskit/datastorage/AMSAnyDSL;
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u00042\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0004\u0008\t\u0010\nJ\u001d\u0010\t\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\t\u0010\rJ\u001d\u0010\t\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000c\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\t\u0010\u000eJ\u001d\u0010\t\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000c\u001a\u00020\u000f\u00a2\u0006\u0004\u0008\t\u0010\u0010J\u001d\u0010\t\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000c\u001a\u00020\u0011\u00a2\u0006\u0004\u0008\u0012\u0010\u0010J\u001d\u0010\t\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000c\u001a\u00020\u0013\u00a2\u0006\u0004\u0008\t\u0010\u0014J\u001d\u0010\t\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000c\u001a\u00020\u0015\u00a2\u0006\u0004\u0008\t\u0010\u0016J\u001d\u0010\t\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000c\u001a\u00020\u0017\u00a2\u0006\u0004\u0008\t\u0010\u0018J\u001d\u0010\t\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000c\u001a\u00020\u0019\u00a2\u0006\u0004\u0008\t\u0010\u001aJ\u001d\u0010\u001b\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000c\u001a\u00020\u0017\u00a2\u0006\u0004\u0008\u001b\u0010\u0018J\u001d\u0010\u001b\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000c\u001a\u00020\u0019\u00a2\u0006\u0004\u0008\u001b\u0010\u001aJ\u001d\u0010\t\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000c\u001a\u00020\u001c\u00a2\u0006\u0004\u0008\t\u0010\u001dJ\u001d\u0010\t\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000c\u001a\u00020\u001e\u00a2\u0006\u0004\u0008\u001f\u0010\u0010J\u001d\u0010\t\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000c\u001a\u00020 \u00a2\u0006\u0004\u0008\t\u0010!J\u0015\u0010#\u001a\u00020\u00082\u0006\u0010\"\u001a\u00020\u0017\u00a2\u0006\u0004\u0008#\u0010$J\r\u0010%\u001a\u00020\u0017\u00a2\u0006\u0004\u0008%\u0010&J/\u0010)\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00080\'H\u0086\u0008\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008)\u0010*J/\u0010,\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\u00080\'H\u0086\u0008\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008,\u0010*J/\u0010-\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00080\'H\u0086\u0008\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008-\u0010*J/\u0010.\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\u00080\'H\u0086\u0008\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008.\u0010*R\u0014\u0010/\u001a\u00020\u00178\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008/\u00100\u0082\u0002\u0007\n\u0005\u0008\u009920\u0001\u00a8\u00061"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;",
        "",
        "<init>",
        "()V",
        "",
        "key",
        "",
        "unused",
        "",
        "put",
        "(Ljava/lang/String;Ljava/lang/Void;)V",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAny;",
        "value",
        "(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAny;)V",
        "(Ljava/lang/String;Ljava/lang/String;)V",
        "",
        "(Ljava/lang/String;J)V",
        "Lai/z;",
        "put-2TYgG_w",
        "",
        "(Ljava/lang/String;D)V",
        "",
        "(Ljava/lang/String;Z)V",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
        "(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;",
        "(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;)V",
        "putByMove",
        "Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;",
        "(Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)V",
        "LHj/a;",
        "put-HG0u8IE",
        "",
        "(Ljava/lang/String;[B)V",
        "map",
        "mergeFrom",
        "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V",
        "build",
        "()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
        "Lkotlin/Function1;",
        "block",
        "putAnyMap",
        "(Ljava/lang/String;Loi/l;)V",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorBuilder;",
        "putAnyVector",
        "putJsonObject",
        "putJsonArray",
        "data",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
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
.field private final data:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 5
    .line 6
    invoke-direct {v0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;->data:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final build()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;->data:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 2
    .line 3
    return-object p0
.end method

.method public final mergeFrom(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V
    .locals 1

    .line 1
    const-string v0, "map"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;->data:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;->merge(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final put(Ljava/lang/String;D)V
    .locals 1

    const-string v0, "key"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;->data:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    new-instance v0, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;

    invoke-direct {v0, p2, p3}, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;-><init>(D)V

    invoke-virtual {p0, p1, v0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;->insert$AMSKit_fullRelease(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAny;)V

    return-void
.end method

.method public final put(Ljava/lang/String;J)V
    .locals 1

    const-string v0, "key"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;->data:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    new-instance v0, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;

    invoke-direct {v0, p2, p3}, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;-><init>(J)V

    invoke-virtual {p0, p1, v0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;->insert$AMSKit_fullRelease(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAny;)V

    return-void
.end method

.method public final put(Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)V
    .locals 1

    const-string v0, "key"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;->data:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    new-instance v0, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;

    invoke-direct {v0, p2}, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;-><init>(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)V

    invoke-virtual {p0, p1, v0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;->insert$AMSKit_fullRelease(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAny;)V

    return-void
.end method

.method public final put(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAny;)V
    .locals 1

    const-string v0, "key"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;->data:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;->insert$AMSKit_fullRelease(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAny;)V

    return-void
.end method

.method public final put(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V
    .locals 1

    const-string v0, "key"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;->data:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    new-instance v0, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;

    invoke-direct {v0, p2}, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;-><init>(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V

    invoke-virtual {p0, p1, v0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;->insert$AMSKit_fullRelease(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAny;)V

    return-void
.end method

.method public final put(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;)V
    .locals 1

    const-string v0, "key"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;->data:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    new-instance v0, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;

    invoke-direct {v0, p2}, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;-><init>(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;)V

    invoke-virtual {p0, p1, v0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;->insert$AMSKit_fullRelease(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAny;)V

    return-void
.end method

.method public final put(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    const-string v0, "key"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;->data:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    new-instance v0, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;

    invoke-direct {v0, p2}, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, p1, v0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;->insert$AMSKit_fullRelease(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAny;)V

    return-void
.end method

.method public final put(Ljava/lang/String;Ljava/lang/Void;)V
    .locals 0

    const-string p2, "key"

    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;->data:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    new-instance p2, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;

    invoke-direct {p2}, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;-><init>()V

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;->insert$AMSKit_fullRelease(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAny;)V

    return-void
.end method

.method public final put(Ljava/lang/String;Z)V
    .locals 1

    const-string v0, "key"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;->data:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    new-instance v0, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;

    invoke-direct {v0, p2}, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;-><init>(Z)V

    invoke-virtual {p0, p1, v0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;->insert$AMSKit_fullRelease(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAny;)V

    return-void
.end method

.method public final put(Ljava/lang/String;[B)V
    .locals 1

    const-string v0, "key"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;->data:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    new-instance v0, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;

    invoke-direct {v0, p2}, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;-><init>([B)V

    invoke-virtual {p0, p1, v0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;->insert$AMSKit_fullRelease(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAny;)V

    return-void
.end method

.method public final put-2TYgG_w(Ljava/lang/String;J)V
    .locals 1

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;->data:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 7
    .line 8
    sget-object v0, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;->Companion:Lcom/apple/mediaservices/amskit/datastorage/AMSAny$Companion;

    .line 9
    .line 10
    invoke-virtual {v0, p2, p3}, Lcom/apple/mediaservices/amskit/datastorage/AMSAny$Companion;->invoke-VKZWuLQ(J)Lcom/apple/mediaservices/amskit/datastorage/AMSAny;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;->insert$AMSKit_fullRelease(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAny;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final put-HG0u8IE(Ljava/lang/String;J)V
    .locals 2

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, p2, p3, v1}, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;-><init>(JLkotlin/jvm/internal/g;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, p1, v0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;->put(Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final putAnyMap(Ljava/lang/String;Loi/l;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Loi/l<",
            "-",
            "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "block"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;

    .line 12
    .line 13
    invoke-direct {v0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-interface {p2, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;->build()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;->putByMove(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final putAnyVector(Ljava/lang/String;Loi/l;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Loi/l<",
            "-",
            "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorBuilder;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "block"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorBuilder;

    .line 12
    .line 13
    invoke-direct {v0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorBuilder;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-interface {p2, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorBuilder;->build()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;->putByMove(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final putByMove(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V
    .locals 1

    const-string v0, "key"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;->data:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    new-instance v0, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;

    invoke-direct {v0, p2}, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;-><init>(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V

    invoke-virtual {p0, p1, v0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;->insertByMove$AMSKit_fullRelease(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAny;)V

    return-void
.end method

.method public final putByMove(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;)V
    .locals 1

    const-string v0, "key"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;->data:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    new-instance v0, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;

    invoke-direct {v0, p2}, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;-><init>(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;)V

    invoke-virtual {p0, p1, v0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;->insertByMove$AMSKit_fullRelease(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAny;)V

    return-void
.end method

.method public final putJsonArray(Ljava/lang/String;Loi/l;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Loi/l<",
            "-",
            "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorBuilder;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "block"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorBuilder;

    .line 12
    .line 13
    invoke-direct {v0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorBuilder;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-interface {p2, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorBuilder;->build()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;->putByMove(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final putJsonObject(Ljava/lang/String;Loi/l;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Loi/l<",
            "-",
            "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "block"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;

    .line 12
    .line 13
    invoke-direct {v0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-interface {p2, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;->build()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;->putByMove(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method
