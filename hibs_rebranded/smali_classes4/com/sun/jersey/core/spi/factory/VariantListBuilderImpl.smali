.class public Lcom/sun/jersey/core/spi/factory/VariantListBuilderImpl;
.super Ljavax/ws/rs/core/Variant$VariantListBuilder;
.source "SourceFile"


# instance fields
.field private final charsets:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final encodings:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final languages:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/util/Locale;",
            ">;"
        }
    .end annotation
.end field

.field private final mediaTypes:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljavax/ws/rs/core/MediaType;",
            ">;"
        }
    .end annotation
.end field

.field private variants:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljavax/ws/rs/core/Variant;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljavax/ws/rs/core/Variant$VariantListBuilder;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/sun/jersey/core/spi/factory/VariantListBuilderImpl;->mediaTypes:Ljava/util/List;

    .line 10
    .line 11
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/sun/jersey/core/spi/factory/VariantListBuilderImpl;->languages:Ljava/util/List;

    .line 17
    .line 18
    new-instance v0, Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lcom/sun/jersey/core/spi/factory/VariantListBuilderImpl;->charsets:Ljava/util/List;

    .line 24
    .line 25
    new-instance v0, Ljava/util/ArrayList;

    .line 26
    .line 27
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, Lcom/sun/jersey/core/spi/factory/VariantListBuilderImpl;->encodings:Ljava/util/List;

    .line 31
    .line 32
    return-void
.end method

.method private addEncodings(Ljavax/ws/rs/core/MediaType;Ljava/util/Locale;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/spi/factory/VariantListBuilderImpl;->encodings:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    invoke-direct {p0, p1, p2, v0}, Lcom/sun/jersey/core/spi/factory/VariantListBuilderImpl;->addVariant(Ljavax/ws/rs/core/MediaType;Ljava/util/Locale;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    goto :goto_1

    .line 14
    :cond_0
    iget-object v0, p0, Lcom/sun/jersey/core/spi/factory/VariantListBuilderImpl;->encodings:Ljava/util/List;

    .line 15
    .line 16
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_1

    .line 25
    .line 26
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    check-cast v1, Ljava/lang/String;

    .line 31
    .line 32
    invoke-direct {p0, p1, p2, v1}, Lcom/sun/jersey/core/spi/factory/VariantListBuilderImpl;->addVariant(Ljavax/ws/rs/core/MediaType;Ljava/util/Locale;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    :goto_1
    return-void
.end method

.method private addLanguages(Ljavax/ws/rs/core/MediaType;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/spi/factory/VariantListBuilderImpl;->languages:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    invoke-direct {p0, p1, v0}, Lcom/sun/jersey/core/spi/factory/VariantListBuilderImpl;->addEncodings(Ljavax/ws/rs/core/MediaType;Ljava/util/Locale;)V

    .line 11
    .line 12
    .line 13
    goto :goto_1

    .line 14
    :cond_0
    iget-object v0, p0, Lcom/sun/jersey/core/spi/factory/VariantListBuilderImpl;->languages:Ljava/util/List;

    .line 15
    .line 16
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_1

    .line 25
    .line 26
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    check-cast v1, Ljava/util/Locale;

    .line 31
    .line 32
    invoke-direct {p0, p1, v1}, Lcom/sun/jersey/core/spi/factory/VariantListBuilderImpl;->addEncodings(Ljavax/ws/rs/core/MediaType;Ljava/util/Locale;)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    :goto_1
    return-void
.end method

.method private addMediaTypes()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/spi/factory/VariantListBuilderImpl;->mediaTypes:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    invoke-direct {p0, v0}, Lcom/sun/jersey/core/spi/factory/VariantListBuilderImpl;->addLanguages(Ljavax/ws/rs/core/MediaType;)V

    .line 11
    .line 12
    .line 13
    goto :goto_1

    .line 14
    :cond_0
    iget-object v0, p0, Lcom/sun/jersey/core/spi/factory/VariantListBuilderImpl;->mediaTypes:Ljava/util/List;

    .line 15
    .line 16
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_1

    .line 25
    .line 26
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    check-cast v1, Ljavax/ws/rs/core/MediaType;

    .line 31
    .line 32
    invoke-direct {p0, v1}, Lcom/sun/jersey/core/spi/factory/VariantListBuilderImpl;->addLanguages(Ljavax/ws/rs/core/MediaType;)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    :goto_1
    return-void
.end method

.method private addVariant(Ljavax/ws/rs/core/MediaType;Ljava/util/Locale;Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/spi/factory/VariantListBuilderImpl;->variants:Ljava/util/List;

    .line 2
    .line 3
    new-instance v1, Ljavax/ws/rs/core/Variant;

    .line 4
    .line 5
    invoke-direct {v1, p1, p2, p3}, Ljavax/ws/rs/core/Variant;-><init>(Ljavax/ws/rs/core/MediaType;Ljava/util/Locale;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public add()Ljavax/ws/rs/core/Variant$VariantListBuilder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/spi/factory/VariantListBuilderImpl;->variants:Ljava/util/List;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/sun/jersey/core/spi/factory/VariantListBuilderImpl;->variants:Ljava/util/List;

    .line 11
    .line 12
    :cond_0
    invoke-direct {p0}, Lcom/sun/jersey/core/spi/factory/VariantListBuilderImpl;->addMediaTypes()V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/sun/jersey/core/spi/factory/VariantListBuilderImpl;->charsets:Ljava/util/List;

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lcom/sun/jersey/core/spi/factory/VariantListBuilderImpl;->languages:Ljava/util/List;

    .line 21
    .line 22
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, Lcom/sun/jersey/core/spi/factory/VariantListBuilderImpl;->encodings:Ljava/util/List;

    .line 26
    .line 27
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, Lcom/sun/jersey/core/spi/factory/VariantListBuilderImpl;->mediaTypes:Ljava/util/List;

    .line 31
    .line 32
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 33
    .line 34
    .line 35
    return-object p0
.end method

.method public build()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljavax/ws/rs/core/Variant;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/spi/factory/VariantListBuilderImpl;->variants:Ljava/util/List;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/sun/jersey/core/spi/factory/VariantListBuilderImpl;->variants:Ljava/util/List;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/sun/jersey/core/spi/factory/VariantListBuilderImpl;->variants:Ljava/util/List;

    .line 13
    .line 14
    return-object v0
.end method

.method public varargs encodings([Ljava/lang/String;)Ljavax/ws/rs/core/Variant$VariantListBuilder;
    .locals 4

    .line 1
    array-length v0, p1

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    if-ge v1, v0, :cond_0

    .line 4
    .line 5
    aget-object v2, p1, v1

    .line 6
    .line 7
    iget-object v3, p0, Lcom/sun/jersey/core/spi/factory/VariantListBuilderImpl;->encodings:Ljava/util/List;

    .line 8
    .line 9
    invoke-interface {v3, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    add-int/lit8 v1, v1, 0x1

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    return-object p0
.end method

.method public varargs languages([Ljava/util/Locale;)Ljavax/ws/rs/core/Variant$VariantListBuilder;
    .locals 4

    .line 1
    array-length v0, p1

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    if-ge v1, v0, :cond_0

    .line 4
    .line 5
    aget-object v2, p1, v1

    .line 6
    .line 7
    iget-object v3, p0, Lcom/sun/jersey/core/spi/factory/VariantListBuilderImpl;->languages:Ljava/util/List;

    .line 8
    .line 9
    invoke-interface {v3, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    add-int/lit8 v1, v1, 0x1

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    return-object p0
.end method

.method public varargs mediaTypes([Ljavax/ws/rs/core/MediaType;)Ljavax/ws/rs/core/Variant$VariantListBuilder;
    .locals 4

    .line 1
    array-length v0, p1

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    if-ge v1, v0, :cond_0

    .line 4
    .line 5
    aget-object v2, p1, v1

    .line 6
    .line 7
    iget-object v3, p0, Lcom/sun/jersey/core/spi/factory/VariantListBuilderImpl;->mediaTypes:Ljava/util/List;

    .line 8
    .line 9
    invoke-interface {v3, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    add-int/lit8 v1, v1, 0x1

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    return-object p0
.end method
