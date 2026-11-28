.class Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;
.super Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "Entry"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<K:",
        "Ljava/lang/Object;",
        "V:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry<",
        "TK;TV;>;"
    }
.end annotation


# instance fields
.field after:Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry<",
            "TK;TV;>;"
        }
    .end annotation
.end field

.field before:Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry<",
            "TK;TV;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(ILjava/lang/Object;Ljava/lang/Object;Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ITK;TV;",
            "Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry<",
            "TK;TV;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;-><init>(ILjava/lang/Object;Ljava/lang/Object;Lcom/sun/jersey/core/util/KeyComparatorHashMap$Entry;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$600(Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;->addBefore(Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private addBefore(Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry<",
            "TK;TV;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;->after:Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;->before:Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;

    .line 4
    .line 5
    iput-object p1, p0, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;->before:Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;

    .line 6
    .line 7
    iput-object p0, p1, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;->after:Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;

    .line 8
    .line 9
    iget-object p1, p0, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;->after:Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;

    .line 10
    .line 11
    iput-object p0, p1, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;->before:Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;

    .line 12
    .line 13
    return-void
.end method

.method private remove()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;->before:Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;->after:Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;

    .line 4
    .line 5
    iput-object v1, v0, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;->after:Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;->after:Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;

    .line 8
    .line 9
    iput-object v0, v1, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;->before:Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public recordAccess(Lcom/sun/jersey/core/util/KeyComparatorHashMap;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/sun/jersey/core/util/KeyComparatorHashMap<",
            "TK;TV;>;)V"
        }
    .end annotation

    .line 1
    check-cast p1, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap;->access$000(Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget v0, p1, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->modCount:I

    .line 10
    .line 11
    add-int/lit8 v0, v0, 0x1

    .line 12
    .line 13
    iput v0, p1, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->modCount:I

    .line 14
    .line 15
    invoke-direct {p0}, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;->remove()V

    .line 16
    .line 17
    .line 18
    invoke-static {p1}, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap;->access$100(Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap;)Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-direct {p0, p1}, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;->addBefore(Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method

.method public recordRemoval(Lcom/sun/jersey/core/util/KeyComparatorHashMap;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/sun/jersey/core/util/KeyComparatorHashMap<",
            "TK;TV;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap$Entry;->remove()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
