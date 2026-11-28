.class public final Lcom/apple/mediaservices/amskit/ratings/RatingsProviderTaskKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0004\u001a\u00020\u0005*\u00060\u0001j\u0002`\u0006H\u0002\u001a\u0010\u0010\u0004\u001a\u00020\u0007*\u00060\u0003j\u0002`\u0008H\u0002\u001a\u000c\u0010\u0004\u001a\u00020\t*\u00020\nH\u0002*\u000c\u0008\u0002\u0010\u0000\"\u00020\u00012\u00020\u0001*\u000c\u0008\u0002\u0010\u0002\"\u00020\u00032\u00020\u0003\u00a8\u0006\u000b"
    }
    d2 = {
        "NativeRatingsStorefront",
        "Lcom/apple/mediaservices/amskit/bindings/RatingsStorefront;",
        "NativeRatingSystem",
        "Lcom/apple/mediaservices/amskit/bindings/RatingSystem;",
        "toPublic",
        "Lcom/apple/mediaservices/amskit/ratings/RatingsStorefront;",
        "Lcom/apple/mediaservices/amskit/ratings/NativeRatingsStorefront;",
        "Lcom/apple/mediaservices/amskit/ratings/RatingSystem;",
        "Lcom/apple/mediaservices/amskit/ratings/NativeRatingSystem;",
        "Lcom/apple/mediaservices/amskit/ratings/ContentRating;",
        "Lcom/apple/mediaservices/amskit/bindings/ContentRating;",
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
.method public static final synthetic access$toPublic(Lcom/apple/mediaservices/amskit/bindings/RatingsStorefront;)Lcom/apple/mediaservices/amskit/ratings/RatingsStorefront;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/ratings/RatingsProviderTaskKt;->toPublic(Lcom/apple/mediaservices/amskit/bindings/RatingsStorefront;)Lcom/apple/mediaservices/amskit/ratings/RatingsStorefront;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final toPublic(Lcom/apple/mediaservices/amskit/bindings/ContentRating;)Lcom/apple/mediaservices/amskit/ratings/ContentRating;
    .locals 9

    .line 30
    new-instance v0, Lcom/apple/mediaservices/amskit/ratings/ContentRating;

    .line 31
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/ContentRating;->contentRatingID()Lorg/bytedeco/javacpp/BytePointer;

    move-result-object v1

    invoke-static {v1}, Lcom/apple/mediaservices/amskit/utils/BytePointerUtilsKt;->stringOrEmpty(Lorg/bytedeco/javacpp/BytePointer;)Ljava/lang/String;

    move-result-object v1

    .line 32
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/ContentRating;->kind()Ljava/lang/String;

    move-result-object v2

    .line 33
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/ContentRating;->label()Ljava/lang/String;

    move-result-object v3

    .line 34
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/ContentRating;->name()Ljava/lang/String;

    move-result-object v4

    .line 35
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/ContentRating;->ratingDescription()Ljava/lang/String;

    move-result-object v5

    .line 36
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/ContentRating;->types()Lcom/apple/mediaservices/amskit/bindings/StringVector;

    move-result-object v6

    const-string v7, "types(...)"

    invoke-static {v6, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v6}, Lcom/apple/mediaservices/amskit/bindings/StringVectorUtilsKt;->asSequence(Lcom/apple/mediaservices/amskit/bindings/StringVector;)LFj/i;

    move-result-object v6

    invoke-static {v6}, LFj/t;->M(LFj/i;)Ljava/util/List;

    move-result-object v6

    .line 37
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/ratings/ContentRatingHelpers;->hasValue(Lcom/apple/mediaservices/amskit/bindings/ContentRating;)Z

    move-result v7

    if-eqz v7, :cond_0

    const-wide/16 v7, 0x0

    .line 38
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

    .line 39
    :goto_1
    invoke-direct/range {v0 .. v7}, Lcom/apple/mediaservices/amskit/ratings/ContentRating;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Long;)V

    return-object v0
.end method

.method private static final toPublic(Lcom/apple/mediaservices/amskit/bindings/RatingSystem;)Lcom/apple/mediaservices/amskit/ratings/RatingSystem;
    .locals 8

    .line 16
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/RatingSystem;->contentRatings()Lcom/apple/mediaservices/amskit/bindings/ContentRatingVector;

    move-result-object v0

    .line 17
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/ContentRatingVector;->size()J

    move-result-wide v1

    invoke-static {v1, v2}, Lui/j;->o(J)Lui/i;

    move-result-object v1

    .line 18
    new-instance v6, Ljava/util/ArrayList;

    const/16 v2, 0xa

    invoke-static {v1, v2}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-direct {v6, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 19
    invoke-virtual {v1}, Lui/g;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    move-object v2, v1

    check-cast v2, Lui/h;

    .line 20
    iget-boolean v2, v2, Lui/h;->c:Z

    if-eqz v2, :cond_0

    .line 21
    move-object v2, v1

    check-cast v2, Lbi/E;

    invoke-virtual {v2}, Lbi/E;->a()J

    move-result-wide v2

    .line 22
    invoke-virtual {v0, v2, v3}, Lcom/apple/mediaservices/amskit/bindings/ContentRatingVector;->get(J)Lcom/apple/mediaservices/amskit/bindings/ContentRating;

    move-result-object v2

    const-string v3, "get(...)"

    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v2}, Lcom/apple/mediaservices/amskit/ratings/RatingsProviderTaskKt;->toPublic(Lcom/apple/mediaservices/amskit/bindings/ContentRating;)Lcom/apple/mediaservices/amskit/ratings/ContentRating;

    move-result-object v2

    .line 23
    invoke-virtual {v6, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 24
    :cond_0
    new-instance v2, Lcom/apple/mediaservices/amskit/ratings/RatingSystem;

    .line 25
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/RatingSystem;->ratingSystemID()Lorg/bytedeco/javacpp/BytePointer;

    move-result-object v0

    invoke-static {v0}, Lcom/apple/mediaservices/amskit/utils/BytePointerUtilsKt;->stringOrEmpty(Lorg/bytedeco/javacpp/BytePointer;)Ljava/lang/String;

    move-result-object v3

    .line 26
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/RatingSystem;->kind()Ljava/lang/String;

    move-result-object v4

    .line 27
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/RatingSystem;->label()Ljava/lang/String;

    move-result-object v5

    .line 28
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/RatingSystem;->types()Lcom/apple/mediaservices/amskit/bindings/StringVector;

    move-result-object p0

    const-string v0, "types(...)"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/StringVectorUtilsKt;->asSequence(Lcom/apple/mediaservices/amskit/bindings/StringVector;)LFj/i;

    move-result-object p0

    invoke-static {p0}, LFj/t;->M(LFj/i;)Ljava/util/List;

    move-result-object v7

    .line 29
    invoke-direct/range {v2 .. v7}, Lcom/apple/mediaservices/amskit/ratings/RatingSystem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V

    return-object v2
.end method

.method private static final toPublic(Lcom/apple/mediaservices/amskit/bindings/RatingsStorefront;)Lcom/apple/mediaservices/amskit/ratings/RatingsStorefront;
    .locals 9

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/RatingsStorefront;->ratingSystems()Lcom/apple/mediaservices/amskit/bindings/RatingSystemVector;

    move-result-object v0

    .line 2
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/RatingSystemVector;->size()J

    move-result-wide v1

    invoke-static {v1, v2}, Lui/j;->o(J)Lui/i;

    move-result-object v1

    .line 3
    new-instance v8, Ljava/util/ArrayList;

    const/16 v2, 0xa

    invoke-static {v1, v2}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-direct {v8, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 4
    invoke-virtual {v1}, Lui/g;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    move-object v2, v1

    check-cast v2, Lui/h;

    .line 5
    iget-boolean v2, v2, Lui/h;->c:Z

    if-eqz v2, :cond_0

    .line 6
    move-object v2, v1

    check-cast v2, Lbi/E;

    invoke-virtual {v2}, Lbi/E;->a()J

    move-result-wide v2

    .line 7
    invoke-virtual {v0, v2, v3}, Lcom/apple/mediaservices/amskit/bindings/RatingSystemVector;->get(J)Lcom/apple/mediaservices/amskit/bindings/RatingSystem;

    move-result-object v2

    const-string v3, "get(...)"

    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v2}, Lcom/apple/mediaservices/amskit/ratings/RatingsProviderTaskKt;->toPublic(Lcom/apple/mediaservices/amskit/bindings/RatingSystem;)Lcom/apple/mediaservices/amskit/ratings/RatingSystem;

    move-result-object v2

    .line 8
    invoke-virtual {v8, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 9
    :cond_0
    new-instance v2, Lcom/apple/mediaservices/amskit/ratings/RatingsStorefront;

    .line 10
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/RatingsStorefront;->storefrontID()Lorg/bytedeco/javacpp/BytePointer;

    move-result-object v0

    invoke-static {v0}, Lcom/apple/mediaservices/amskit/utils/BytePointerUtilsKt;->stringOrEmpty(Lorg/bytedeco/javacpp/BytePointer;)Ljava/lang/String;

    move-result-object v3

    .line 11
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/RatingsStorefront;->name()Lorg/bytedeco/javacpp/BytePointer;

    move-result-object v0

    invoke-static {v0}, Lcom/apple/mediaservices/amskit/utils/BytePointerUtilsKt;->stringOrEmpty(Lorg/bytedeco/javacpp/BytePointer;)Ljava/lang/String;

    move-result-object v4

    .line 12
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/RatingsStorefront;->defaultLanguage()Lorg/bytedeco/javacpp/BytePointer;

    move-result-object v0

    invoke-static {v0}, Lcom/apple/mediaservices/amskit/utils/BytePointerUtilsKt;->stringOrEmpty(Lorg/bytedeco/javacpp/BytePointer;)Ljava/lang/String;

    move-result-object v5

    .line 13
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/RatingsStorefront;->supportedLanguages()Lcom/apple/mediaservices/amskit/bindings/StringVector;

    move-result-object v0

    const-string v1, "supportedLanguages(...)"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, Lcom/apple/mediaservices/amskit/bindings/StringVectorUtilsKt;->asSequence(Lcom/apple/mediaservices/amskit/bindings/StringVector;)LFj/i;

    move-result-object v0

    invoke-static {v0}, LFj/t;->M(LFj/i;)Ljava/util/List;

    move-result-object v6

    .line 14
    sget-object v0, Lcom/apple/mediaservices/amskit/ratings/RatingsInfoMediaType;->Companion:Lcom/apple/mediaservices/amskit/ratings/RatingsInfoMediaType$Companion;

    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/RatingsStorefront;->mediaType()B

    move-result p0

    invoke-virtual {v0, p0}, Lcom/apple/mediaservices/amskit/ratings/RatingsInfoMediaType$Companion;->fromNative(B)Lcom/apple/mediaservices/amskit/ratings/RatingsInfoMediaType;

    move-result-object v7

    .line 15
    invoke-direct/range {v2 .. v8}, Lcom/apple/mediaservices/amskit/ratings/RatingsStorefront;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/apple/mediaservices/amskit/ratings/RatingsInfoMediaType;Ljava/util/List;)V

    return-object v2
.end method
