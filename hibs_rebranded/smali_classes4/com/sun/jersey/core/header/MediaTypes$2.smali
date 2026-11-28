.class final Lcom/sun/jersey/core/header/MediaTypes$2;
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
        "Ljava/util/List<",
        "+",
        "Ljavax/ws/rs/core/MediaType;",
        ">;>;"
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
.method public bridge synthetic compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Ljava/util/List;

    check-cast p2, Ljava/util/List;

    invoke-virtual {p0, p1, p2}, Lcom/sun/jersey/core/header/MediaTypes$2;->compare(Ljava/util/List;Ljava/util/List;)I

    move-result p1

    return p1
.end method

.method public compare(Ljava/util/List;Ljava/util/List;)I
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Ljavax/ws/rs/core/MediaType;",
            ">;",
            "Ljava/util/List<",
            "+",
            "Ljavax/ws/rs/core/MediaType;",
            ">;)I"
        }
    .end annotation

    .line 2
    sget-object v0, Lcom/sun/jersey/core/header/MediaTypes;->MEDIA_TYPE_COMPARATOR:Ljava/util/Comparator;

    invoke-virtual {p0, p1}, Lcom/sun/jersey/core/header/MediaTypes$2;->getLeastSpecific(Ljava/util/List;)Ljavax/ws/rs/core/MediaType;

    move-result-object p1

    invoke-virtual {p0, p2}, Lcom/sun/jersey/core/header/MediaTypes$2;->getLeastSpecific(Ljava/util/List;)Ljavax/ws/rs/core/MediaType;

    move-result-object p2

    invoke-interface {v0, p1, p2}, Ljava/util/Comparator;->compare(Ljava/lang/Object;Ljava/lang/Object;)I

    move-result p1

    return p1
.end method

.method public getLeastSpecific(Ljava/util/List;)Ljavax/ws/rs/core/MediaType;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Ljavax/ws/rs/core/MediaType;",
            ">;)",
            "Ljavax/ws/rs/core/MediaType;"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    add-int/lit8 v0, v0, -0x1

    .line 6
    .line 7
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Ljavax/ws/rs/core/MediaType;

    .line 12
    .line 13
    return-object p1
.end method
