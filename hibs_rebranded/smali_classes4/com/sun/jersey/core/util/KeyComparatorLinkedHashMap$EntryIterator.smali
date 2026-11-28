.class Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$EntryIterator;
.super Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$LinkedHashIterator;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "EntryIterator"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap<",
        "TK;TV;>.",
        "LinkedHashIterator<",
        "Ljava/util/Map$Entry<",
        "TK;TV;>;>;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap;


# direct methods
.method private constructor <init>(Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$EntryIterator;->this$0:Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap;

    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$LinkedHashIterator;-><init>(Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap;Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$1;)V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap;Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$1;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$EntryIterator;-><init>(Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap;)V

    return-void
.end method


# virtual methods
.method public bridge synthetic next()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$EntryIterator;->next()Ljava/util/Map$Entry;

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
    invoke-virtual {p0}, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$LinkedHashIterator;->nextEntry()Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;

    move-result-object v0

    return-object v0
.end method
