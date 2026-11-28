.class Lcom/sun/jersey/core/util/KeyComparatorHashMap$KeyIterator;
.super Lcom/sun/jersey/core/util/KeyComparatorHashMap$HashIterator;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/sun/jersey/core/util/KeyComparatorHashMap;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "KeyIterator"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/sun/jersey/core/util/KeyComparatorHashMap<",
        "TK;TV;>.HashIterator<TK;>;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/sun/jersey/core/util/KeyComparatorHashMap;


# direct methods
.method private constructor <init>(Lcom/sun/jersey/core/util/KeyComparatorHashMap;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/sun/jersey/core/util/KeyComparatorHashMap$KeyIterator;->this$0:Lcom/sun/jersey/core/util/KeyComparatorHashMap;

    invoke-direct {p0, p1}, Lcom/sun/jersey/core/util/KeyComparatorHashMap$HashIterator;-><init>(Lcom/sun/jersey/core/util/KeyComparatorHashMap;)V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/sun/jersey/core/util/KeyComparatorHashMap;Lcom/sun/jersey/core/util/KeyComparatorHashMap$1;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/sun/jersey/core/util/KeyComparatorHashMap$KeyIterator;-><init>(Lcom/sun/jersey/core/util/KeyComparatorHashMap;)V

    return-void
.end method


# virtual methods
.method public next()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TK;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/sun/jersey/core/util/KeyComparatorHashMap$HashIterator;->nextEntry()Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;->getKey()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method
