.class final Lcom/sun/jersey/core/header/reader/HttpHeaderReader$9;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Comparator;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/sun/jersey/core/header/reader/HttpHeaderReader;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Comparator<",
        "Lcom/sun/jersey/core/header/QualityFactor;",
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
.method public compare(Lcom/sun/jersey/core/header/QualityFactor;Lcom/sun/jersey/core/header/QualityFactor;)I
    .locals 0

    .line 2
    invoke-interface {p2}, Lcom/sun/jersey/core/header/QualityFactor;->getQuality()I

    move-result p2

    invoke-interface {p1}, Lcom/sun/jersey/core/header/QualityFactor;->getQuality()I

    move-result p1

    sub-int/2addr p2, p1

    return p2
.end method

.method public bridge synthetic compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Lcom/sun/jersey/core/header/QualityFactor;

    check-cast p2, Lcom/sun/jersey/core/header/QualityFactor;

    invoke-virtual {p0, p1, p2}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader$9;->compare(Lcom/sun/jersey/core/header/QualityFactor;Lcom/sun/jersey/core/header/QualityFactor;)I

    move-result p1

    return p1
.end method
