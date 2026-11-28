.class final Lcom/sun/jersey/core/header/reader/HttpHeaderReader$6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Comparator;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->readAcceptMediaType(Ljava/lang/String;Ljava/util/List;)Ljava/util/List;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Comparator<",
        "Lcom/sun/jersey/core/header/AcceptableMediaType;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic val$priorityMediaTypes:Ljava/util/List;


# direct methods
.method public constructor <init>(Ljava/util/List;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReader$6;->val$priorityMediaTypes:Ljava/util/List;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public compare(Lcom/sun/jersey/core/header/AcceptableMediaType;Lcom/sun/jersey/core/header/AcceptableMediaType;)I
    .locals 8

    .line 2
    iget-object v0, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReader$6;->val$priorityMediaTypes:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    const/4 v1, 0x0

    const v2, 0xf4240

    const/4 v2, 0x0

    const v3, 0xf4240

    const v4, 0xf4240

    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/sun/jersey/core/header/QualitySourceMediaType;

    const/4 v6, 0x1

    if-nez v1, :cond_1

    .line 3
    invoke-static {p1, v5}, Lcom/sun/jersey/core/header/MediaTypes;->typeEquals(Ljavax/ws/rs/core/MediaType;Ljavax/ws/rs/core/MediaType;)Z

    move-result v7

    if-eqz v7, :cond_1

    .line 4
    invoke-virtual {p1}, Lcom/sun/jersey/core/header/AcceptableMediaType;->getQuality()I

    move-result v1

    invoke-virtual {v5}, Lcom/sun/jersey/core/header/QualitySourceMediaType;->getQualitySource()I

    move-result v4

    mul-int v1, v1, v4

    move v4, v1

    const/4 v1, 0x1

    goto :goto_0

    :cond_1
    if-nez v2, :cond_0

    .line 5
    invoke-static {p2, v5}, Lcom/sun/jersey/core/header/MediaTypes;->typeEquals(Ljavax/ws/rs/core/MediaType;Ljavax/ws/rs/core/MediaType;)Z

    move-result v7

    if-eqz v7, :cond_0

    .line 6
    invoke-virtual {p2}, Lcom/sun/jersey/core/header/AcceptableMediaType;->getQuality()I

    move-result v2

    invoke-virtual {v5}, Lcom/sun/jersey/core/header/QualitySourceMediaType;->getQualitySource()I

    move-result v3

    mul-int v2, v2, v3

    move v3, v2

    const/4 v2, 0x1

    goto :goto_0

    :cond_2
    sub-int/2addr v3, v4

    if-eqz v3, :cond_3

    return v3

    .line 7
    :cond_3
    invoke-virtual {p2}, Lcom/sun/jersey/core/header/AcceptableMediaType;->getQuality()I

    move-result v0

    invoke-virtual {p1}, Lcom/sun/jersey/core/header/AcceptableMediaType;->getQuality()I

    move-result v1

    sub-int/2addr v0, v1

    if-eqz v0, :cond_4

    return v0

    .line 8
    :cond_4
    sget-object v0, Lcom/sun/jersey/core/header/MediaTypes;->MEDIA_TYPE_COMPARATOR:Ljava/util/Comparator;

    invoke-interface {v0, p1, p2}, Ljava/util/Comparator;->compare(Ljava/lang/Object;Ljava/lang/Object;)I

    move-result p1

    return p1
.end method

.method public bridge synthetic compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Lcom/sun/jersey/core/header/AcceptableMediaType;

    check-cast p2, Lcom/sun/jersey/core/header/AcceptableMediaType;

    invoke-virtual {p0, p1, p2}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader$6;->compare(Lcom/sun/jersey/core/header/AcceptableMediaType;Lcom/sun/jersey/core/header/AcceptableMediaType;)I

    move-result p1

    return p1
.end method
