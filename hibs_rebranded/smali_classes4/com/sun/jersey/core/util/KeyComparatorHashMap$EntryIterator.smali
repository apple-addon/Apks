.class Lcom/sun/jersey/core/util/KeyComparatorHashMap$EntryIterator;
.super Lcom/sun/jersey/core/util/KeyComparatorHashMap$HashIterator;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/sun/jersey/core/util/KeyComparatorHashMap;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "EntryIterator"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/sun/jersey/core/util/KeyComparatorHashMap<",
        "TK;TV;>.HashIterator<",
        "Ljava/util/Map$Entry<",
        "TK;TV;>;>;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/sun/jersey/core/util/KeyComparatorHashMap;


# direct methods
.method private constructor <init>(Lcom/sun/jersey/core/util/KeyComparatorHashMap;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap$EntryIterator;->this$0:Lcom/sun/jersey/core/util/KeyComparatorHashMap;

    invoke-direct {p0, p1}, Lcom/sun/jersey/core/util/KeyComparatorHashMap$HashIterator;-><init>(Lcom/sun/jersey/core/util/KeyComparatorHashMap;)V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/sun/jersey/core/util/KeyComparatorHashMap;Lcom/sun/jersey/core/util/KeyComparatorHashMap$1;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/sun/jersey/core/util/KeyComparatorHashMap$EntryIterator;-><init>(Lcom/sun/jersey/core/util/KeyComparatorHashMap;)V

    return-void
.end method


# virtual methods
.method public bridge synthetic next()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/sun/jersey/core/util/KeyComparatorHashMap$EntryIterator;->next()Ljava/util/Map$Entry;

    move-result-object v0

    return-object v0
.end method

.method public next()Ljava/util/Map$Entry;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map$Entry<",
            "TK;TV;>;"
        }
    .end annotation

    .line 2
    invoke-virtual {p0}, Lcom/sun/jersey/core/util/KeyComparatorHashMap$HashIterator;->nextEntry()Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    move-result-object v0

    return-object v0
.end method
