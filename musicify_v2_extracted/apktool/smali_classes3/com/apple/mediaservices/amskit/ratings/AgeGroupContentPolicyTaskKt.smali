.class public final Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyTaskKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0007\u001a\u00020\u0002*\u00060\u0004j\u0002`\u0008H\u0002\u001a\u0010\u0010\u0007\u001a\u00020\t*\u00060\u0006j\u0002`\nH\u0002*\u0016\u0010\u0000\"\u0008\u0012\u0004\u0012\u00020\u00020\u00012\u0008\u0012\u0004\u0012\u00020\u00020\u0001*\u000c\u0008\u0002\u0010\u0003\"\u00020\u00042\u00020\u0004*\u000c\u0008\u0002\u0010\u0005\"\u00020\u00062\u00020\u0006\u00a8\u0006\u000b"
    }
    d2 = {
        "AgeGroupContentPolicyResult",
        "",
        "Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicy;",
        "NativeAgeGroupContentPolicy",
        "Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicy;",
        "NativeContentRating",
        "Lcom/apple/mediaservices/amskit/bindings/ContentRating;",
        "toPublic",
        "Lcom/apple/mediaservices/amskit/ratings/NativeAgeGroupContentPolicy;",
        "Lcom/apple/mediaservices/amskit/ratings/ContentRating;",
        "Lcom/apple/mediaservices/amskit/ratings/NativeContentRating;",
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
.method public static final synthetic access$toPublic(Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicy;)Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicy;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyTaskKt;->toPublic(Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicy;)Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicy;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final toPublic(Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicy;)Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicy;
    .locals 5

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicy;->recommendedContentRatings()Lcom/apple/mediaservices/amskit/bindings/ContentRatingVector;

    move-result-object v0

    .line 2
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/ContentRatingVector;->size()J

    move-result-wide v1

    invoke-static {v1, v2}, Lui/j;->o(J)Lui/i;

    move-result-object v1

    .line 3
    new-instance v2, Ljava/util/ArrayList;

    const/16 v3, 0xa

    invoke-static {v1, v3}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    move-result v3

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 4
    invoke-virtual {v1}, Lui/g;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    move-object v3, v1

    check-cast v3, Lui/h;

    .line 5
    iget-boolean v3, v3, Lui/h;->c:Z

    if-eqz v3, :cond_0

    .line 6
    move-object v3, v1

    check-cast v3, Lbi/E;

    invoke-virtual {v3}, Lbi/E;->a()J

    move-result-wide v3

    .line 7
    invoke-virtual {v0, v3, v4}, Lcom/apple/mediaservices/amskit/bindings/ContentRatingVector;->get(J)Lcom/apple/mediaservices/amskit/bindings/ContentRating;

    move-result-object v3

    const-string v4, "get(...)"

    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v3}, Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyTaskKt;->toPublic(Lcom/apple/mediaservices/amskit/bindings/ContentRating;)Lcom/apple/mediaservices/amskit/ratings/ContentRating;

    move-result-object v3

    .line 8
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 9
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicy;

    .line 10
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicy;->identifier()Lorg/bytedeco/javacpp/BytePointer;

    move-result-object v1

    invoke-static {v1}, Lcom/apple/mediaservices/amskit/utils/BytePointerUtilsKt;->stringOrEmpty(Lorg/bytedeco/javacpp/BytePointer;)Ljava/lang/String;

    move-result-object v1

    .line 11
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicy;->ageGroup()Ljava/lang/String;

    move-result-object v3

    .line 12
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicy;->allowPurchases()Z

    move-result p0

    .line 13
    invoke-direct {v0, v1, v3, p0, v2}, Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicy;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;)V

    return-object v0
.end method

.method private static final toPublic(Lcom/apple/mediaservices/amskit/bindings/ContentRating;)Lcom/apple/mediaservices/amskit/ratings/ContentRating;
    .locals 9

    .line 14
    new-instance v0, Lcom/apple/mediaservices/amskit/ratings/ContentRating;

    .line 15
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/ContentRating;->contentRatingID()Lorg/bytedeco/javacpp/BytePointer;

    move-result-object v1

    invoke-static {v1}, Lcom/apple/mediaservices/amskit/utils/BytePointerUtilsKt;->stringOrEmpty(Lorg/bytedeco/javacpp/BytePointer;)Ljava/lang/String;

    move-result-object v1

    .line 16
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/ContentRating;->kind()Ljava/lang/String;

    move-result-object v2

    .line 17
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/ContentRating;->label()Ljava/lang/String;

    move-result-object v3

    .line 18
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/ContentRating;->name()Ljava/lang/String;

    move-result-object v4

    .line 19
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/ContentRating;->ratingDescription()Ljava/lang/String;

    move-result-object v5

    .line 20
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/ContentRating;->types()Lcom/apple/mediaservices/amskit/bindings/StringVector;

    move-result-object v6

    const-string v7, "types(...)"

    invoke-static {v6, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v6}, Lcom/apple/mediaservices/amskit/bindings/StringVectorUtilsKt;->asSequence(Lcom/apple/mediaservices/amskit/bindings/StringVector;)LFj/i;

    move-result-object v6

    invoke-static {v6}, LFj/t;->M(LFj/i;)Ljava/util/List;

    move-result-object v6

    .line 21
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/ratings/ContentRatingHelpers;->hasValue(Lcom/apple/mediaservices/amskit/bindings/ContentRating;)Z

    move-result v7

    if-eqz v7, :cond_0

    const-wide/16 v7, 0x0

    .line 22
    invoke-static {p0, v7, v8}, Lcom/apple/mediaservices/amskit/bindings/ratings/ContentRatingHelpers;->valueOrDefault(Lcom/apple/mediaservices/amskit/bindings/ContentRating;J)J

    move-result-wide v7

    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p0

    :goto_0
    move-object v7, p0

    goto :goto_1

    :cond_0
    const/4 p0, 0x0

    goto :goto_0

    .line 23
    :goto_1
    invoke-direct/range {v0 .. v7}, Lcom/apple/mediaservices/amskit/ratings/ContentRating;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Long;)V

    return-object v0
.end method
