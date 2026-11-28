.class public final Lcom/apple/android/music/typeadapter/StorePlatformDataSerializer;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lbk/c;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lbk/c<",
        "Ljava/util/Map<",
        "Ljava/lang/String;",
        "+",
        "Lcom/apple/android/music/model/CollectionItemView;",
        ">;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u00c6\u0002\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J3\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0012\u0010\u000c\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u000bH\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ;\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\t2\u0012\u0010\u000c\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u000b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J+\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00152\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J#\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u001b\u001a\u00020\u001aH\u0016\u00a2\u0006\u0004\u0008\u001c\u0010\u001dR\u001a\u0010\u001f\u001a\u00020\u001e8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u001f\u0010 \u001a\u0004\u0008!\u0010\"\u00a8\u0006#"
    }
    d2 = {
        "Lcom/apple/android/music/typeadapter/StorePlatformDataSerializer;",
        "Lbk/c;",
        "",
        "",
        "Lcom/apple/android/music/model/CollectionItemView;",
        "<init>",
        "()V",
        "Lgk/k;",
        "jsonDecoder",
        "Lgk/y;",
        "containerObject",
        "",
        "results",
        "",
        "parseContainerObject",
        "(Lgk/k;Lgk/y;Ljava/util/Map;)V",
        "resultsObject",
        "",
        "isProductResults",
        "parseResultsObject",
        "(Lgk/k;Lgk/y;Ljava/util/Map;Z)V",
        "Lek/d;",
        "encoder",
        "value",
        "serialize",
        "(Lek/d;Ljava/util/Map;)V",
        "Lek/c;",
        "decoder",
        "deserialize",
        "(Lek/c;)Ljava/util/Map;",
        "Ldk/e;",
        "descriptor",
        "Ldk/e;",
        "getDescriptor",
        "()Ldk/e;",
        "SV_DataModel_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final INSTANCE:Lcom/apple/android/music/typeadapter/StorePlatformDataSerializer;

.field private static final descriptor:Ldk/e;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/typeadapter/StorePlatformDataSerializer;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/typeadapter/StorePlatformDataSerializer;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/typeadapter/StorePlatformDataSerializer;->INSTANCE:Lcom/apple/android/music/typeadapter/StorePlatformDataSerializer;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    new-array v0, v0, [Ldk/e;

    .line 10
    .line 11
    const-string v1, "StorePlatformData"

    .line 12
    .line 13
    invoke-static {v1, v0}, Ldk/h;->b(Ljava/lang/String;[Ldk/e;)Ldk/f;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sput-object v0, Lcom/apple/android/music/typeadapter/StorePlatformDataSerializer;->descriptor:Ldk/e;

    .line 18
    .line 19
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final parseContainerObject(Lgk/k;Lgk/y;Ljava/util/Map;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lgk/k;",
            "Lgk/y;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "results"

    .line 2
    .line 3
    invoke-virtual {p2, v0}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lgk/l;

    .line 8
    .line 9
    instance-of v1, v0, Lgk/y;

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p2}, Lgk/y;->toString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    const/4 v1, 0x0

    .line 18
    const-string v2, "product"

    .line 19
    .line 20
    invoke-static {p2, v2, v1}, LGj/A;->F(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 21
    .line 22
    .line 23
    move-result p2

    .line 24
    check-cast v0, Lgk/y;

    .line 25
    .line 26
    invoke-direct {p0, p1, v0, p3, p2}, Lcom/apple/android/music/typeadapter/StorePlatformDataSerializer;->parseResultsObject(Lgk/k;Lgk/y;Ljava/util/Map;Z)V

    .line 27
    .line 28
    .line 29
    :cond_0
    return-void
.end method

.method private final parseResultsObject(Lgk/k;Lgk/y;Ljava/util/Map;Z)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lgk/k;",
            "Lgk/y;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;Z)V"
        }
    .end annotation

    .line 1
    iget-object p0, p2, Lgk/y;->a:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    :catch_0
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result p2

    .line 15
    if-eqz p2, :cond_2

    .line 16
    .line 17
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    check-cast p2, Ljava/util/Map$Entry;

    .line 22
    .line 23
    invoke-interface {p2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Ljava/lang/String;

    .line 28
    .line 29
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    check-cast p2, Lgk/l;

    .line 34
    .line 35
    :try_start_0
    invoke-interface {p1}, Lgk/k;->g()Lgk/c;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    iget-object v2, v1, Lgk/c;->b:Lik/c;

    .line 40
    .line 41
    const-class v3, Lcom/apple/android/music/model/CollectionItemView;

    .line 42
    .line 43
    sget-object v4, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 44
    .line 45
    invoke-virtual {v4, v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    const-string v4, "module"

    .line 50
    .line 51
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    sget-object v4, Lbi/x;->a:Lbi/x;

    .line 55
    .line 56
    invoke-virtual {v2, v3, v4}, Lik/c;->Q0(Lvi/d;Ljava/util/List;)Lbk/c;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    if-nez v2, :cond_1

    .line 61
    .line 62
    new-instance v2, Lbk/f;

    .line 63
    .line 64
    invoke-direct {v2, v3}, Lbk/f;-><init>(Lvi/d;)V

    .line 65
    .line 66
    .line 67
    :cond_1
    invoke-virtual {v1, v2, p2}, Lgk/c;->a(Lbk/b;Lgk/l;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 72
    .line 73
    invoke-interface {p3, v0, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    if-eqz p4, :cond_0

    .line 77
    .line 78
    const-string v0, "productItem"

    .line 79
    .line 80
    invoke-interface {p3, v0, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 81
    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_2
    return-void
.end method


# virtual methods
.method public bridge synthetic deserialize(Lek/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/typeadapter/StorePlatformDataSerializer;->deserialize(Lek/c;)Ljava/util/Map;

    move-result-object p0

    return-object p0
.end method

.method public deserialize(Lek/c;)Ljava/util/Map;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lek/c;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;"
        }
    .end annotation

    const-string v0, "decoder"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    instance-of v0, p1, Lgk/k;

    if-eqz v0, :cond_0

    check-cast p1, Lgk/k;

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    if-eqz p1, :cond_8

    .line 3
    invoke-interface {p1}, Lgk/k;->A()Lgk/l;

    move-result-object v0

    .line 4
    new-instance v1, Ljava/util/LinkedHashMap;

    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 5
    instance-of v2, v0, Lgk/y;

    if-nez v2, :cond_1

    goto/16 :goto_4

    .line 6
    :cond_1
    check-cast v0, Lgk/y;

    const-string v2, "results"

    invoke-virtual {v0, v2}, Lgk/y;->containsKey(Ljava/lang/Object;)Z

    move-result v3

    const/4 v4, 0x0

    const-string v5, "works"

    if-nez v3, :cond_5

    invoke-virtual {v0, v5}, Lgk/y;->containsKey(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    goto :goto_2

    .line 7
    :cond_2
    iget-object v0, v0, Lgk/y;->a:Ljava/util/Map;

    .line 8
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v0

    .line 9
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_3
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_7

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Map$Entry;

    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lgk/l;

    .line 10
    const-string v5, "lockup"

    invoke-static {v3, v5, v4}, LGj/A;->F(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v5

    if-nez v5, :cond_4

    const-string v5, "product"

    invoke-static {v3, v5, v4}, LGj/A;->F(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v5

    if-nez v5, :cond_4

    const-string v5, "artist"

    invoke-static {v3, v5, v4}, LGj/A;->F(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v3

    if-eqz v3, :cond_3

    .line 11
    :cond_4
    instance-of v3, v2, Lgk/y;

    if-eqz v3, :cond_3

    .line 12
    check-cast v2, Lgk/y;

    invoke-direct {p0, p1, v2, v1}, Lcom/apple/android/music/typeadapter/StorePlatformDataSerializer;->parseContainerObject(Lgk/k;Lgk/y;Ljava/util/Map;)V

    goto :goto_1

    .line 13
    :cond_5
    :goto_2
    invoke-virtual {v0, v2}, Lgk/y;->containsKey(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_6

    .line 14
    invoke-virtual {v0, v2}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lgk/l;

    goto :goto_3

    .line 15
    :cond_6
    invoke-virtual {v0, v5}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lgk/l;

    .line 16
    :goto_3
    instance-of v2, v0, Lgk/y;

    if-eqz v2, :cond_7

    .line 17
    check-cast v0, Lgk/y;

    invoke-direct {p0, p1, v0, v1, v4}, Lcom/apple/android/music/typeadapter/StorePlatformDataSerializer;->parseResultsObject(Lgk/k;Lgk/y;Ljava/util/Map;Z)V

    :cond_7
    :goto_4
    return-object v1

    .line 18
    :cond_8
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "This serializer can only be used with JSON"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public getDescriptor()Ldk/e;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/typeadapter/StorePlatformDataSerializer;->descriptor:Ldk/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public bridge synthetic serialize(Lek/d;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Ljava/util/Map;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/typeadapter/StorePlatformDataSerializer;->serialize(Lek/d;Ljava/util/Map;)V

    return-void
.end method

.method public serialize(Lek/d;Ljava/util/Map;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lek/d;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;)V"
        }
    .end annotation

    const-string p0, "encoder"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "value"

    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    instance-of p0, p1, Lgk/p;

    if-eqz p0, :cond_0

    check-cast p1, Lgk/p;

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    if-eqz p1, :cond_1

    .line 3
    new-instance p0, Lgk/y;

    sget-object p2, Lbi/y;->a:Lbi/y;

    invoke-direct {p0, p2}, Lgk/y;-><init>(Ljava/util/Map;)V

    invoke-interface {p1, p0}, Lgk/p;->E(Lgk/l;)V

    return-void

    .line 4
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "This serializer can only be used with JSON"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method
