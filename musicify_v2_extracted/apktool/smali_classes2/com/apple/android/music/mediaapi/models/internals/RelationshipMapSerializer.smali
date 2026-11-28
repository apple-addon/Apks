.class public final Lcom/apple/android/music/mediaapi/models/internals/RelationshipMapSerializer;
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
        "Lcom/apple/android/music/mediaapi/models/internals/Relationship;",
        ">;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u00c6\u0002\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0008\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nJ+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000c\u001a\u00020\u000b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010R \u0010\u0012\u001a\u00020\u00118\u0016X\u0096\u0004\u00a2\u0006\u0012\n\u0004\u0008\u0012\u0010\u0013\u0012\u0004\u0008\u0016\u0010\u0006\u001a\u0004\u0008\u0014\u0010\u0015\u00a8\u0006\u0017"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/models/internals/RelationshipMapSerializer;",
        "Lbk/c;",
        "",
        "",
        "Lcom/apple/android/music/mediaapi/models/internals/Relationship;",
        "<init>",
        "()V",
        "Lek/c;",
        "decoder",
        "deserialize",
        "(Lek/c;)Ljava/util/Map;",
        "Lek/d;",
        "encoder",
        "value",
        "",
        "serialize",
        "(Lek/d;Ljava/util/Map;)V",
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
.field public static final INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/RelationshipMapSerializer;

.field private static final descriptor:Ldk/e;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/models/internals/RelationshipMapSerializer;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/mediaapi/models/internals/RelationshipMapSerializer;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/mediaapi/models/internals/RelationshipMapSerializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/RelationshipMapSerializer;

    .line 7
    .line 8
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 9
    .line 10
    sget-object v0, Lfk/o0;->b:Lfk/g0;

    .line 11
    .line 12
    sget-object v1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->Companion:Lcom/apple/android/music/mediaapi/models/internals/Relationship$Companion;

    .line 13
    .line 14
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship$Companion;->serializer()Lbk/c;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-interface {v1}, Lbk/j;->getDescriptor()Ldk/e;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    const-string v2, "keyDescriptor"

    .line 23
    .line 24
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    const-string v2, "valueDescriptor"

    .line 28
    .line 29
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    new-instance v2, Lfk/D;

    .line 33
    .line 34
    invoke-direct {v2, v0, v1}, Lfk/D;-><init>(Ldk/e;Ldk/e;)V

    .line 35
    .line 36
    .line 37
    sput-object v2, Lcom/apple/android/music/mediaapi/models/internals/RelationshipMapSerializer;->descriptor:Ldk/e;

    .line 38
    .line 39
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

.method public static synthetic getDescriptor$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method private static final serialize$lambda$14$lambda$13$lambda$12$lambda$10(Lcom/apple/android/music/mediaapi/models/internals/Relationship;Lgk/c;Lgk/e;)Lkotlin/Unit;
    .locals 6

    .line 1
    const-string v0, "$this$putJsonArray"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    array-length v0, p0

    .line 13
    const/4 v1, 0x0

    .line 14
    :goto_0
    if-ge v1, v0, :cond_0

    .line 15
    .line 16
    aget-object v2, p0, v1

    .line 17
    .line 18
    new-instance v3, Lbk/f;

    .line 19
    .line 20
    sget-object v4, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 21
    .line 22
    const-class v5, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 23
    .line 24
    invoke-virtual {v4, v5}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 25
    .line 26
    .line 27
    move-result-object v4

    .line 28
    invoke-direct {v3, v4}, Lbk/f;-><init>(Lvi/d;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    invoke-static {p1, v2, v3}, Lhk/Z;->a(Lgk/c;Ljava/lang/Object;Lbk/j;)Lgk/l;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-virtual {p2, v2}, Lgk/e;->a(Lgk/l;)V

    .line 39
    .line 40
    .line 41
    add-int/lit8 v1, v1, 0x1

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 45
    .line 46
    return-object p0
.end method

.method private static final serialize$lambda$14$lambda$13$lambda$12$lambda$8$lambda$7(Ljava/lang/String;Lgk/z;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "$this$putJsonObject"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "title"

    .line 7
    .line 8
    invoke-static {p1, v0, p0}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    return-object p0
.end method


# virtual methods
.method public bridge synthetic deserialize(Lek/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/models/internals/RelationshipMapSerializer;->deserialize(Lek/c;)Ljava/util/Map;

    move-result-object p0

    return-object p0
.end method

.method public deserialize(Lek/c;)Ljava/util/Map;
    .locals 22
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lek/c;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/internals/Relationship;",
            ">;"
        }
    .end annotation

    move-object/from16 v0, p1

    const-string v1, "decoder"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v1, Ljava/util/LinkedHashMap;

    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 3
    instance-of v2, v0, Lgk/k;

    if-eqz v2, :cond_0

    check-cast v0, Lgk/k;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_12

    .line 4
    invoke-interface {v0}, Lgk/k;->g()Lgk/c;

    move-result-object v2

    .line 5
    invoke-interface {v0}, Lgk/k;->A()Lgk/l;

    move-result-object v0

    .line 6
    instance-of v4, v0, Lgk/y;

    if-eqz v4, :cond_11

    .line 7
    check-cast v0, Ljava/util/Map;

    .line 8
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_11

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map$Entry;

    .line 9
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lgk/l;

    .line 10
    instance-of v6, v0, Lgk/y;

    if-eqz v6, :cond_10

    .line 11
    new-instance v6, Lkotlin/jvm/internal/F;

    invoke-direct {v6}, Lkotlin/jvm/internal/F;-><init>()V

    const/4 v7, 0x0

    new-array v8, v7, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    iput-object v8, v6, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 12
    invoke-static {v0}, Lgk/m;->k(Lgk/l;)Lgk/y;

    move-result-object v8

    const-string v9, "href"

    invoke-virtual {v8, v9}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lgk/l;

    if-eqz v8, :cond_2

    invoke-static {v8}, Lgk/m;->l(Lgk/l;)Lgk/B;

    move-result-object v8

    .line 13
    instance-of v9, v8, Lgk/w;

    if-eqz v9, :cond_1

    const/4 v8, 0x0

    goto :goto_2

    :cond_1
    invoke-virtual {v8}, Lgk/B;->d()Ljava/lang/String;

    move-result-object v8

    :goto_2
    move-object v10, v8

    goto :goto_3

    :cond_2
    const/4 v10, 0x0

    .line 14
    :goto_3
    invoke-static {v0}, Lgk/m;->k(Lgk/l;)Lgk/y;

    move-result-object v8

    const-string v9, "next"

    invoke-virtual {v8, v9}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lgk/l;

    if-eqz v8, :cond_4

    invoke-static {v8}, Lgk/m;->l(Lgk/l;)Lgk/B;

    move-result-object v8

    .line 15
    instance-of v9, v8, Lgk/w;

    if-eqz v9, :cond_3

    const/4 v8, 0x0

    goto :goto_4

    :cond_3
    invoke-virtual {v8}, Lgk/B;->d()Ljava/lang/String;

    move-result-object v8

    :goto_4
    move-object v11, v8

    goto :goto_5

    :cond_4
    const/4 v11, 0x0

    .line 16
    :goto_5
    invoke-static {v0}, Lgk/m;->k(Lgk/l;)Lgk/y;

    move-result-object v8

    const-string v9, "attributes"

    invoke-virtual {v8, v9}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lgk/l;

    if-eqz v8, :cond_b

    invoke-static {v8}, Lgk/m;->k(Lgk/l;)Lgk/y;

    move-result-object v8

    .line 17
    const-string v9, "title"

    invoke-virtual {v8, v9}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lgk/l;

    if-eqz v9, :cond_6

    invoke-static {v9}, Lgk/m;->l(Lgk/l;)Lgk/B;

    move-result-object v9

    .line 18
    instance-of v12, v9, Lgk/w;

    if-eqz v12, :cond_5

    goto :goto_6

    :cond_5
    invoke-virtual {v9}, Lgk/B;->d()Ljava/lang/String;

    move-result-object v9

    goto :goto_7

    :cond_6
    :goto_6
    const/4 v9, 0x0

    .line 19
    :goto_7
    const-string v12, "shortTitle"

    invoke-virtual {v8, v12}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Lgk/l;

    if-eqz v12, :cond_8

    invoke-static {v12}, Lgk/m;->l(Lgk/l;)Lgk/B;

    move-result-object v12

    .line 20
    instance-of v13, v12, Lgk/w;

    if-eqz v13, :cond_7

    goto :goto_8

    :cond_7
    invoke-virtual {v12}, Lgk/B;->d()Ljava/lang/String;

    move-result-object v12

    goto :goto_9

    :cond_8
    :goto_8
    const/4 v12, 0x0

    .line 21
    :goto_9
    const-string v13, "subtitle"

    invoke-virtual {v8, v13}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lgk/l;

    if-eqz v8, :cond_a

    invoke-static {v8}, Lgk/m;->l(Lgk/l;)Lgk/B;

    move-result-object v8

    .line 22
    instance-of v13, v8, Lgk/w;

    if-eqz v13, :cond_9

    goto :goto_a

    :cond_9
    invoke-virtual {v8}, Lgk/B;->d()Ljava/lang/String;

    move-result-object v8

    goto :goto_b

    :cond_a
    :goto_a
    const/4 v8, 0x0

    :goto_b
    move-object v14, v8

    move-object v13, v12

    move-object v12, v9

    goto :goto_c

    :cond_b
    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    .line 23
    :goto_c
    invoke-static {v0}, Lgk/m;->k(Lgk/l;)Lgk/y;

    move-result-object v8

    const-string v9, "data"

    invoke-virtual {v8, v9}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lgk/l;

    if-eqz v8, :cond_e

    invoke-static {v8}, Lgk/m;->j(Lgk/l;)Lgk/d;

    move-result-object v8

    .line 24
    new-instance v9, Ljava/util/ArrayList;

    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 25
    iget-object v8, v8, Lgk/d;->a:Ljava/util/List;

    invoke-interface {v8}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v8

    .line 26
    :cond_c
    :goto_d
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v15

    if-eqz v15, :cond_d

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v15

    .line 27
    check-cast v15, Lgk/l;

    .line 28
    :try_start_0
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v16, Lcom/apple/android/music/mediaapi/models/MediaEntity;->Companion:Lcom/apple/android/music/mediaapi/models/MediaEntity$Companion;

    invoke-virtual/range {v16 .. v16}, Lcom/apple/android/music/mediaapi/models/MediaEntity$Companion;->serializer()Lbk/c;

    move-result-object v3

    invoke-virtual {v2, v3, v15}, Lgk/c;->a(Lbk/b;Lgk/l;)Ljava/lang/Object;

    move-result-object v3

    .line 29
    check-cast v3, Lcom/apple/android/music/mediaapi/models/MediaEntity;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_e

    :catch_0
    const/4 v3, 0x0

    :goto_e
    if-eqz v3, :cond_c

    .line 30
    invoke-virtual {v9, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_d

    .line 31
    :cond_d
    new-array v3, v7, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    invoke-virtual {v9, v3}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v3

    .line 32
    iput-object v3, v6, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 33
    :cond_e
    invoke-static {v0}, Lgk/m;->k(Lgk/l;)Lgk/y;

    move-result-object v0

    const-string v3, "meta"

    invoke-virtual {v0, v3}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lgk/l;

    if-eqz v0, :cond_f

    .line 34
    :try_start_1
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v3, Lcom/apple/android/music/mediaapi/models/internals/Meta;->Companion:Lcom/apple/android/music/mediaapi/models/internals/Meta$Companion;

    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Meta$Companion;->serializer()Lbk/c;

    move-result-object v3

    invoke-static {v3}, Lck/a;->b(Lbk/c;)Lbk/c;

    move-result-object v3

    invoke-virtual {v2, v3, v0}, Lgk/c;->a(Lbk/b;Lgk/l;)Ljava/lang/Object;

    move-result-object v3
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_2

    .line 35
    :try_start_2
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    goto :goto_10

    :catch_1
    move-exception v0

    goto :goto_f

    :catch_2
    move-exception v0

    const/4 v3, 0x0

    .line 36
    :goto_f
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    goto :goto_10

    :cond_f
    const/4 v3, 0x0

    .line 37
    :goto_10
    new-instance v9, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 38
    iget-object v0, v6, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    move-object v15, v0

    check-cast v15, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    const/4 v6, 0x0

    .line 39
    invoke-static {v15, v6}, LC9/G;->h([Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/collection/mediaapi/fragment/m0;)Ljava/util/LinkedHashMap;

    move-result-object v16

    .line 40
    move-object/from16 v18, v3

    check-cast v18, Lcom/apple/android/music/mediaapi/models/internals/Meta;

    const/16 v17, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x280

    const/16 v21, 0x0

    .line 41
    invoke-direct/range {v9 .. v21}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;Lcom/apple/android/music/mediaapi/repository/MediaApiPage;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/Attributes;ILkotlin/jvm/internal/g;)V

    invoke-interface {v1, v5, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto/16 :goto_1

    :cond_10
    const/4 v6, 0x0

    goto/16 :goto_1

    :cond_11
    return-object v1

    .line 42
    :cond_12
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Expected JSON decoder"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public getDescriptor()Ldk/e;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/mediaapi/models/internals/RelationshipMapSerializer;->descriptor:Ldk/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public bridge synthetic serialize(Lek/d;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Ljava/util/Map;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/mediaapi/models/internals/RelationshipMapSerializer;->serialize(Lek/d;Ljava/util/Map;)V

    return-void
.end method

.method public serialize(Lek/d;Ljava/util/Map;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lek/d;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/internals/Relationship;",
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
    if-eqz p1, :cond_6

    .line 3
    invoke-interface {p1}, Lgk/p;->g()Lgk/c;

    move-result-object p0

    .line 4
    new-instance v0, Lgk/z;

    invoke-direct {v0}, Lgk/z;-><init>()V

    .line 5
    invoke-interface {p2}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p2

    invoke-interface {p2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_1
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_5

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    .line 6
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 7
    new-instance v3, Lgk/z;

    invoke-direct {v3}, Lgk/z;-><init>()V

    .line 8
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getHref()Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_1

    const-string v5, "href"

    invoke-static {v3, v5, v4}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 9
    :cond_1
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getNext()Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_2

    const-string v5, "next"

    invoke-static {v3, v5, v4}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 10
    :cond_2
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getTitle()Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_3

    .line 11
    new-instance v5, Lgk/z;

    invoke-direct {v5}, Lgk/z;-><init>()V

    .line 12
    invoke-static {v4, v5}, Lcom/apple/android/music/mediaapi/models/internals/RelationshipMapSerializer;->serialize$lambda$14$lambda$13$lambda$12$lambda$8$lambda$7(Ljava/lang/String;Lgk/z;)Lkotlin/Unit;

    .line 13
    invoke-virtual {v5}, Lgk/z;->a()Lgk/y;

    move-result-object v4

    .line 14
    const-string v5, "attributes"

    invoke-virtual {v3, v4, v5}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 15
    :cond_3
    new-instance v4, Lgk/e;

    invoke-direct {v4}, Lgk/e;-><init>()V

    .line 16
    invoke-static {v1, p0, v4}, Lcom/apple/android/music/mediaapi/models/internals/RelationshipMapSerializer;->serialize$lambda$14$lambda$13$lambda$12$lambda$10(Lcom/apple/android/music/mediaapi/models/internals/Relationship;Lgk/c;Lgk/e;)Lkotlin/Unit;

    .line 17
    invoke-virtual {v4}, Lgk/e;->b()Lgk/d;

    move-result-object v4

    .line 18
    const-string v5, "data"

    invoke-virtual {v3, v4, v5}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 19
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    move-result-object v1

    if-eqz v1, :cond_4

    .line 20
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v4, Lcom/apple/android/music/mediaapi/models/internals/Meta;->Companion:Lcom/apple/android/music/mediaapi/models/internals/Meta$Companion;

    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Meta$Companion;->serializer()Lbk/c;

    move-result-object v4

    invoke-virtual {p0, v4, v1}, Lgk/c;->c(Lbk/c;Ljava/lang/Object;)Lgk/l;

    move-result-object v1

    .line 21
    const-string v4, "meta"

    invoke-virtual {v3, v1, v4}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 22
    :cond_4
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 23
    invoke-virtual {v3}, Lgk/z;->a()Lgk/y;

    move-result-object v1

    .line 24
    invoke-virtual {v0, v1, v2}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    goto :goto_1

    .line 25
    :cond_5
    invoke-virtual {v0}, Lgk/z;->a()Lgk/y;

    move-result-object p0

    .line 26
    invoke-interface {p1, p0}, Lgk/p;->E(Lgk/l;)V

    return-void

    .line 27
    :cond_6
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "Expected JSON encoder"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method
