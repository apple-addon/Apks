.class public final Lcom/apple/android/music/mediaapi/models/internals/PreviewsSerializer;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lbk/c;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lbk/c<",
        "Ljava/util/List<",
        "+",
        "Lcom/apple/android/music/mediaapi/models/internals/Preview;",
        ">;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u00c6\u0002\u0018\u00002\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u001d\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\tJ%\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u000c\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0002H\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000fR \u0010\u0011\u001a\u00020\u00108\u0016X\u0096\u0004\u00a2\u0006\u0012\n\u0004\u0008\u0011\u0010\u0012\u0012\u0004\u0008\u0015\u0010\u0005\u001a\u0004\u0008\u0013\u0010\u0014\u00a8\u0006\u0016"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/models/internals/PreviewsSerializer;",
        "Lbk/c;",
        "",
        "Lcom/apple/android/music/mediaapi/models/internals/Preview;",
        "<init>",
        "()V",
        "Lek/c;",
        "decoder",
        "deserialize",
        "(Lek/c;)Ljava/util/List;",
        "Lek/d;",
        "encoder",
        "value",
        "",
        "serialize",
        "(Lek/d;Ljava/util/List;)V",
        "Ldk/e;",
        "descriptor",
        "Ldk/e;",
        "getDescriptor",
        "()Ldk/e;",
        "getDescriptor$annotations",
        "SV_MediaApi_release"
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
.field public static final INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/PreviewsSerializer;

.field private static final descriptor:Ldk/e;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/models/internals/PreviewsSerializer;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/mediaapi/models/internals/PreviewsSerializer;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/mediaapi/models/internals/PreviewsSerializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/PreviewsSerializer;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    new-array v0, v0, [Ldk/e;

    .line 10
    .line 11
    const-string v2, "Preview"

    .line 12
    .line 13
    invoke-static {v2}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-nez v1, :cond_0

    .line 18
    .line 19
    new-instance v6, Ldk/a;

    .line 20
    .line 21
    invoke-direct {v6, v2}, Ldk/a;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-static {v6}, Lcom/apple/android/music/mediaapi/models/internals/PreviewsSerializer;->descriptor$lambda$0(Ldk/a;)Lkotlin/Unit;

    .line 25
    .line 26
    .line 27
    new-instance v1, Ldk/f;

    .line 28
    .line 29
    sget-object v3, Ldk/j$a;->a:Ldk/j$a;

    .line 30
    .line 31
    iget-object v4, v6, Ldk/a;->c:Ljava/util/ArrayList;

    .line 32
    .line 33
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    invoke-static {v0}, Lbi/n;->m0([Ljava/lang/Object;)Ljava/util/List;

    .line 38
    .line 39
    .line 40
    move-result-object v5

    .line 41
    invoke-direct/range {v1 .. v6}, Ldk/f;-><init>(Ljava/lang/String;Ldk/i;ILjava/util/List;Ldk/a;)V

    .line 42
    .line 43
    .line 44
    new-instance v0, Lfk/d;

    .line 45
    .line 46
    invoke-direct {v0, v1}, Lfk/O;-><init>(Ldk/e;)V

    .line 47
    .line 48
    .line 49
    sput-object v0, Lcom/apple/android/music/mediaapi/models/internals/PreviewsSerializer;->descriptor:Ldk/e;

    .line 50
    .line 51
    return-void

    .line 52
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 53
    .line 54
    const-string v1, "Blank serial names are prohibited"

    .line 55
    .line 56
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    throw v0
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

.method private static final descriptor$lambda$0(Ldk/a;)Lkotlin/Unit;
    .locals 4

    .line 1
    const-string v0, "$this$buildClassSerialDescriptor"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Ldk/d$i;->a:Ldk/d$i;

    .line 7
    .line 8
    const-string v1, "url"

    .line 9
    .line 10
    invoke-static {v1, v0}, Ldk/h;->a(Ljava/lang/String;Ldk/d;)Lfk/g0;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    const/4 v3, 0x4

    .line 15
    invoke-static {p0, v1, v2, v3}, Ldk/a;->b(Ldk/a;Ljava/lang/String;Ldk/e;I)V

    .line 16
    .line 17
    .line 18
    const-string v1, "hlsUrl"

    .line 19
    .line 20
    invoke-static {v1, v0}, Ldk/h;->a(Ljava/lang/String;Ldk/d;)Lfk/g0;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-static {p0, v1, v0, v3}, Ldk/a;->b(Ldk/a;Ljava/lang/String;Ldk/e;I)V

    .line 25
    .line 26
    .line 27
    const/4 v0, 0x0

    .line 28
    new-array v0, v0, [Ldk/e;

    .line 29
    .line 30
    const-string v1, "Artwork"

    .line 31
    .line 32
    invoke-static {v1, v0}, Ldk/h;->b(Ljava/lang/String;[Ldk/e;)Ldk/f;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    const-string v1, "artwork"

    .line 37
    .line 38
    invoke-static {p0, v1, v0, v3}, Ldk/a;->b(Ldk/a;Ljava/lang/String;Ldk/e;I)V

    .line 39
    .line 40
    .line 41
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 42
    .line 43
    return-object p0
.end method

.method public static synthetic getDescriptor$annotations()V
    .locals 0

    .line 1
    return-void
.end method


# virtual methods
.method public bridge synthetic deserialize(Lek/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/models/internals/PreviewsSerializer;->deserialize(Lek/c;)Ljava/util/List;

    move-result-object p0

    return-object p0
.end method

.method public deserialize(Lek/c;)Ljava/util/List;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lek/c;",
            ")",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/internals/Preview;",
            ">;"
        }
    .end annotation

    const-string p0, "decoder"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    instance-of p0, p1, Lgk/k;

    const/4 v0, 0x0

    if-eqz p0, :cond_0

    check-cast p1, Lgk/k;

    goto :goto_0

    :cond_0
    move-object p1, v0

    :goto_0
    if-eqz p1, :cond_d

    .line 3
    new-instance p0, Ljava/util/ArrayList;

    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    invoke-interface {p1}, Lgk/k;->A()Lgk/l;

    move-result-object v1

    .line 5
    instance-of v2, v1, Lgk/d;

    if-nez v2, :cond_1

    goto/16 :goto_3

    .line 6
    :cond_1
    check-cast v1, Lgk/d;

    .line 7
    iget-object v1, v1, Lgk/d;->a:Ljava/util/List;

    .line 8
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    .line 9
    :cond_2
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_c

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lgk/l;

    .line 10
    instance-of v3, v2, Lgk/y;

    if-eqz v3, :cond_2

    .line 11
    check-cast v2, Ljava/util/Map;

    .line 12
    invoke-interface {v2}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v2

    move-object v3, v0

    move-object v4, v3

    move-object v5, v4

    :catch_0
    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_b

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/util/Map$Entry;

    .line 13
    invoke-interface {v6}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    invoke-interface {v6}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lgk/l;

    .line 14
    invoke-virtual {v7}, Ljava/lang/String;->hashCode()I

    move-result v8

    const v9, -0x48608100

    if-eq v8, v9, :cond_8

    const v9, -0x2ba0a80c

    if-eq v8, v9, :cond_6

    const v9, 0x1c56f

    if-eq v8, v9, :cond_3

    goto :goto_2

    :cond_3
    const-string v8, "url"

    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_4

    goto :goto_2

    .line 15
    :cond_4
    invoke-static {v6}, Lgk/m;->l(Lgk/l;)Lgk/B;

    move-result-object v3

    .line 16
    instance-of v6, v3, Lgk/w;

    if-eqz v6, :cond_5

    move-object v3, v0

    goto :goto_2

    :cond_5
    invoke-virtual {v3}, Lgk/B;->d()Ljava/lang/String;

    move-result-object v3

    goto :goto_2

    .line 17
    :cond_6
    const-string v8, "artwork"

    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_7

    goto :goto_2

    .line 18
    :cond_7
    :try_start_0
    invoke-interface {p1}, Lgk/k;->g()Lgk/c;

    move-result-object v7

    sget-object v8, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->Companion:Lcom/apple/android/music/mediaapi/models/internals/Artwork$Companion;

    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/internals/Artwork$Companion;->serializer()Lbk/c;

    move-result-object v8

    invoke-virtual {v7, v8, v6}, Lgk/c;->a(Lbk/b;Lgk/l;)Ljava/lang/Object;

    move-result-object v5
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    .line 19
    :cond_8
    const-string v8, "hlsUrl"

    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_9

    goto :goto_2

    .line 20
    :cond_9
    invoke-static {v6}, Lgk/m;->l(Lgk/l;)Lgk/B;

    move-result-object v4

    .line 21
    instance-of v6, v4, Lgk/w;

    if-eqz v6, :cond_a

    move-object v4, v0

    goto :goto_2

    :cond_a
    invoke-virtual {v4}, Lgk/B;->d()Ljava/lang/String;

    move-result-object v4

    goto :goto_2

    .line 22
    :cond_b
    new-instance v2, Lcom/apple/android/music/mediaapi/models/internals/Preview;

    check-cast v5, Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    invoke-direct {v2, v3, v4, v5}, Lcom/apple/android/music/mediaapi/models/internals/Preview;-><init>(Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Artwork;)V

    invoke-virtual {p0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_1

    :cond_c
    :goto_3
    return-object p0

    .line 23
    :cond_d
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "Error with deserialization of Previews"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public getDescriptor()Ldk/e;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/mediaapi/models/internals/PreviewsSerializer;->descriptor:Ldk/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public bridge synthetic serialize(Lek/d;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Ljava/util/List;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/mediaapi/models/internals/PreviewsSerializer;->serialize(Lek/d;Ljava/util/List;)V

    return-void
.end method

.method public serialize(Lek/d;Ljava/util/List;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lek/d;",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/internals/Preview;",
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
    if-eqz p1, :cond_5

    .line 3
    new-instance p0, Lgk/e;

    invoke-direct {p0}, Lgk/e;-><init>()V

    .line 4
    check-cast p2, Ljava/lang/Iterable;

    .line 5
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_1
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/Preview;

    .line 6
    new-instance v1, Lgk/z;

    invoke-direct {v1}, Lgk/z;-><init>()V

    .line 7
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Preview;->getUrl()Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_1

    const-string v3, "url"

    invoke-static {v2}, Lgk/m;->c(Ljava/lang/String;)Lgk/B;

    move-result-object v2

    invoke-virtual {v1, v2, v3}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 8
    :cond_1
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Preview;->getHlsUrl()Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_2

    const-string v3, "hlsUrl"

    invoke-static {v2}, Lgk/m;->c(Ljava/lang/String;)Lgk/B;

    move-result-object v2

    invoke-virtual {v1, v2, v3}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 9
    :cond_2
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Preview;->getArtwork()Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    move-result-object v0

    if-eqz v0, :cond_3

    .line 10
    :try_start_0
    const-string v2, "artwork"

    invoke-interface {p1}, Lgk/p;->g()Lgk/c;

    move-result-object v3

    sget-object v4, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->Companion:Lcom/apple/android/music/mediaapi/models/internals/Artwork$Companion;

    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Artwork$Companion;->serializer()Lbk/c;

    move-result-object v4

    invoke-virtual {v3, v4, v0}, Lgk/c;->c(Lbk/c;Ljava/lang/Object;)Lgk/l;

    move-result-object v0

    invoke-virtual {v1, v0, v2}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    :catch_0
    :cond_3
    invoke-virtual {v1}, Lgk/z;->a()Lgk/y;

    move-result-object v0

    .line 12
    invoke-virtual {p0, v0}, Lgk/e;->a(Lgk/l;)V

    goto :goto_1

    .line 13
    :cond_4
    invoke-virtual {p0}, Lgk/e;->b()Lgk/d;

    move-result-object p0

    .line 14
    invoke-interface {p1, p0}, Lgk/p;->E(Lgk/l;)V

    return-void

    .line 15
    :cond_5
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "Error with serialization of Previews"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method
