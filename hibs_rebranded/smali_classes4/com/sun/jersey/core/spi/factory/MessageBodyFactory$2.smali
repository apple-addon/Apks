.class Lcom/sun/jersey/core/spi/factory/MessageBodyFactory$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Comparator;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->initWriters(Ljava/util/Map;Ljava/util/List;Ljava/util/Set;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Comparator<",
        "Lcom/sun/jersey/core/spi/factory/MessageBodyFactory$MessageBodyWriterPair;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;

.field final synthetic val$dc:Lcom/sun/jersey/core/spi/factory/MessageBodyFactory$DistanceComparator;


# direct methods
.method public constructor <init>(Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;Lcom/sun/jersey/core/spi/factory/MessageBodyFactory$DistanceComparator;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory$2;->this$0:Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory$2;->val$dc:Lcom/sun/jersey/core/spi/factory/MessageBodyFactory$DistanceComparator;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public compare(Lcom/sun/jersey/core/spi/factory/MessageBodyFactory$MessageBodyWriterPair;Lcom/sun/jersey/core/spi/factory/MessageBodyFactory$MessageBodyWriterPair;)I
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory$2;->val$dc:Lcom/sun/jersey/core/spi/factory/MessageBodyFactory$DistanceComparator;

    iget-object p1, p1, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory$MessageBodyWriterPair;->mbw:Ljavax/ws/rs/ext/MessageBodyWriter;

    iget-object p2, p2, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory$MessageBodyWriterPair;->mbw:Ljavax/ws/rs/ext/MessageBodyWriter;

    invoke-virtual {v0, p1, p2}, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory$DistanceComparator;->compare(Ljava/lang/Object;Ljava/lang/Object;)I

    move-result p1

    return p1
.end method

.method public bridge synthetic compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory$MessageBodyWriterPair;

    check-cast p2, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory$MessageBodyWriterPair;

    invoke-virtual {p0, p1, p2}, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory$2;->compare(Lcom/sun/jersey/core/spi/factory/MessageBodyFactory$MessageBodyWriterPair;Lcom/sun/jersey/core/spi/factory/MessageBodyFactory$MessageBodyWriterPair;)I

    move-result p1

    return p1
.end method
