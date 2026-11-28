.class Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionaryIterator;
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
    name = "CFDictionaryIterator"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Iterator<",
        "Landroid/util/Pair<",
        "Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;",
        "Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;",
        ">;>;"
    }
.end annotation


# instance fields
.field private final dictionary:Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;

.field private index:I

.field private final keys:Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;

.field private final size:J


# direct methods
.method public constructor <init>(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionaryIterator;->dictionary:Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;

    .line 5
    .line 6
    invoke-static {p1}, Lcom/apple/android/mediaservices/javanative/common/CFTypes;->CFDictionaryGetCount(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;)J

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    iput-wide v0, p0, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionaryIterator;->size:J

    .line 11
    .line 12
    new-instance v2, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;

    .line 13
    .line 14
    long-to-int v0, v0

    .line 15
    invoke-direct {v2, v0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;-><init>(I)V

    .line 16
    .line 17
    .line 18
    iput-object v2, p0, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionaryIterator;->keys:Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;

    .line 19
    .line 20
    const/4 p0, 0x0

    .line 21
    invoke-static {p1, v2, p0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes;->CFDictionaryGetKeysAndValues(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public hasNext()Z
    .locals 4

    .line 1
    iget-wide v0, p0, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionaryIterator;->size:J

    .line 2
    .line 3
    iget p0, p0, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionaryIterator;->index:I

    .line 4
    .line 5
    int-to-long v2, p0

    .line 6
    cmp-long p0, v0, v2

    .line 7
    .line 8
    if-lez p0, :cond_0

    .line 9
    .line 10
    const/4 p0, 0x1

    .line 11
    return p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return p0
.end method

.method public next()Landroid/util/Pair;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroid/util/Pair<",
            "Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;",
            "Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;",
            ">;"
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionaryIterator;->keys:Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;

    iget v1, p0, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionaryIterator;->index:I

    int-to-long v1, v1

    invoke-virtual {v0, v1, v2}, Lorg/bytedeco/javacpp/Pointer;->position(J)Lorg/bytedeco/javacpp/Pointer;

    .line 3
    iget-object v0, p0, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionaryIterator;->keys:Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;

    iget v1, p0, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionaryIterator;->index:I

    add-int/lit8 v1, v1, 0x1

    int-to-long v1, v1

    invoke-virtual {v0, v1, v2}, Lorg/bytedeco/javacpp/Pointer;->limit(J)Lorg/bytedeco/javacpp/Pointer;

    .line 4
    new-instance v0, Landroid/util/Pair;

    iget-object v1, p0, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionaryIterator;->keys:Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;

    iget-object v2, p0, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionaryIterator;->dictionary:Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;

    invoke-static {v2, v1}, Lcom/apple/android/mediaservices/javanative/common/CFTypes;->CFDictionaryGetValue(Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionary;Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;)Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFType;

    move-result-object v2

    invoke-direct {v0, v1, v2}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 5
    iget v1, p0, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionaryIterator;->index:I

    add-int/lit8 v1, v1, 0x1

    iput v1, p0, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionaryIterator;->index:I

    return-object v0
.end method

.method public bridge synthetic next()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/mediaservices/javanative/common/CFTypes$CFDictionaryIterator;->next()Landroid/util/Pair;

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
