.class final Lcom/sun/jersey/core/header/MediaTypes$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Comparator;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/sun/jersey/core/header/MediaTypes;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Comparator<",
        "Lcom/sun/jersey/core/header/QualitySourceMediaType;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public compare(Lcom/sun/jersey/core/header/QualitySourceMediaType;Lcom/sun/jersey/core/header/QualitySourceMediaType;)I
    .locals 2

    .line 2
    invoke-virtual {p2}, Lcom/sun/jersey/core/header/QualitySourceMediaType;->getQualitySource()I

    move-result v0

    invoke-virtual {p1}, Lcom/sun/jersey/core/header/QualitySourceMediaType;->getQualitySource()I

    move-result v1

    sub-int/2addr v0, v1

    if-eqz v0, :cond_0

    return v0

    .line 3
    :cond_0
    sget-object v0, Lcom/sun/jersey/core/header/MediaTypes;->MEDIA_TYPE_COMPARATOR:Ljava/util/Comparator;

    invoke-interface {v0, p1, p2}, Ljava/util/Comparator;->compare(Ljava/lang/Object;Ljava/lang/Object;)I

    move-result p1

    return p1
.end method

.method public bridge synthetic compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Lcom/sun/jersey/core/header/QualitySourceMediaType;

    check-cast p2, Lcom/sun/jersey/core/header/QualitySourceMediaType;

    invoke-virtual {p0, p1, p2}, Lcom/sun/jersey/core/header/MediaTypes$3;->compare(Lcom/sun/jersey/core/header/QualitySourceMediaType;Lcom/sun/jersey/core/header/QualitySourceMediaType;)I

    move-result p1

    return p1
.end method
