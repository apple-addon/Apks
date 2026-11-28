.class Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArrayIterator;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/util/Iterator;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/mediaservices/javanative/common/CFTypes;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "CFArrayIterator"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Iterator<",
        "Lorg/bytedeco/javacpp/Pointer;",
        ">;"
    }
.end annotation


# instance fields
.field private final array:Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArray;

.field private index:I


# direct methods
.method public constructor <init>(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArray;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArrayIterator;->index:I

    .line 6
    .line 7
    iput-object p1, p0, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArrayIterator;->array:Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArray;

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public hasNext()Z
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArrayIterator;->array:Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArray;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes;->CFArrayGetCount(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArray;)J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    iget p0, p0, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArrayIterator;->index:I

    .line 8
    .line 9
    int-to-long v2, p0

    .line 10
    cmp-long p0, v0, v2

    .line 11
    .line 12
    if-lez p0, :cond_0

    .line 13
    .line 14
    const/4 p0, 0x1

    .line 15
    return p0

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    return p0
.end method

.method public bridge synthetic next()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArrayIterator;->next()Lorg/bytedeco/javacpp/Pointer;

    move-result-object p0

    return-object p0
.end method

.method public next()Lorg/bytedeco/javacpp/Pointer;
    .locals 3

    .line 2
    iget-object v0, p0, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArrayIterator;->array:Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArray;

    iget v1, p0, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArrayIterator;->index:I

    add-int/lit8 v2, v1, 0x1

    iput v2, p0, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArrayIterator;->index:I

    int-to-long v1, v1

    invoke-static {v0, v1, v2}, Lcom/apple/android/mediaservices/javanative/common/CFTypes;->CFArrayGetValueAtIndex(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFArray;J)Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;

    move-result-object p0

    return-object p0
.end method

.method public remove()V
    .locals 1

    .line 1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v0, "remove"

    .line 4
    .line 5
    invoke-direct {p0, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p0
.end method
