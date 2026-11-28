.class Lcom/sun/jersey/core/spi/factory/MessageBodyFactory$MessageBodyWriterPair;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "MessageBodyWriterPair"
.end annotation


# instance fields
.field final mbw:Ljavax/ws/rs/ext/MessageBodyWriter;

.field final types:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljavax/ws/rs/core/MediaType;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljavax/ws/rs/ext/MessageBodyWriter;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljavax/ws/rs/ext/MessageBodyWriter;",
            "Ljava/util/List<",
            "Ljavax/ws/rs/core/MediaType;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory$MessageBodyWriterPair;->mbw:Ljavax/ws/rs/ext/MessageBodyWriter;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory$MessageBodyWriterPair;->types:Ljava/util/List;

    .line 7
    .line 8
    return-void
.end method
