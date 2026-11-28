.class public Lorg/greenrobot/essentials/collections/Multimap;
.super Lorg/greenrobot/essentials/collections/AbstractMultimap;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lorg/greenrobot/essentials/collections/Multimap$ListType;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<K:",
        "Ljava/lang/Object;",
        "V:",
        "Ljava/lang/Object;",
        ">",
        "Lorg/greenrobot/essentials/collections/AbstractMultimap<",
        "TK;TV;",
        "Ljava/util/List<",
        "TV;>;>;"
    }
.end annotation


# instance fields
.field private final listType:Lorg/greenrobot/essentials/collections/Multimap$ListType;


# direct methods
.method public constructor <init>(Ljava/util/Map;Lorg/greenrobot/essentials/collections/Multimap$ListType;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "TK;",
            "Ljava/util/List<",
            "TV;>;>;",
            "Lorg/greenrobot/essentials/collections/Multimap$ListType;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lorg/greenrobot/essentials/collections/AbstractMultimap;-><init>(Ljava/util/Map;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lorg/greenrobot/essentials/collections/Multimap;->listType:Lorg/greenrobot/essentials/collections/Multimap$ListType;

    .line 5
    .line 6
    if-eqz p2, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 10
    .line 11
    const-string p2, "List type may not be null"

    .line 12
    .line 13
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    throw p1
.end method

.method public static create()Lorg/greenrobot/essentials/collections/Multimap;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">()",
            "Lorg/greenrobot/essentials/collections/Multimap<",
            "TK;TV;>;"
        }
    .end annotation

    .line 1
    sget-object v0, Lorg/greenrobot/essentials/collections/Multimap$ListType;->REGULAR:Lorg/greenrobot/essentials/collections/Multimap$ListType;

    invoke-static {v0}, Lorg/greenrobot/essentials/collections/Multimap;->create(Lorg/greenrobot/essentials/collections/Multimap$ListType;)Lorg/greenrobot/essentials/collections/Multimap;

    move-result-object v0

    return-object v0
.end method

.method public static create(Lorg/greenrobot/essentials/collections/Multimap$ListType;)Lorg/greenrobot/essentials/collections/Multimap;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/greenrobot/essentials/collections/Multimap$ListType;",
            ")",
            "Lorg/greenrobot/essentials/collections/Multimap<",
            "TK;TV;>;"
        }
    .end annotation

    .line 2
    new-instance v0, Lorg/greenrobot/essentials/collections/Multimap;

    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    invoke-direct {v0, v1, p0}, Lorg/greenrobot/essentials/collections/Multimap;-><init>(Ljava/util/Map;Lorg/greenrobot/essentials/collections/Multimap$ListType;)V

    return-object v0
.end method


# virtual methods
.method public bridge synthetic createNewCollection()Ljava/util/Collection;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lorg/greenrobot/essentials/collections/Multimap;->createNewCollection()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public createNewCollection()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "TV;>;"
        }
    .end annotation

    .line 2
    sget-object v0, Lorg/greenrobot/essentials/collections/Multimap$1;->$SwitchMap$org$greenrobot$essentials$collections$Multimap$ListType:[I

    iget-object v1, p0, Lorg/greenrobot/essentials/collections/Multimap;->listType:Lorg/greenrobot/essentials/collections/Multimap$ListType;

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    aget v0, v0, v1

    const/4 v1, 0x1

    if-eq v0, v1, :cond_2

    const/4 v1, 0x2

    if-eq v0, v1, :cond_1

    const/4 v1, 0x3

    if-ne v0, v1, :cond_0

    .line 3
    new-instance v0, Ljava/util/LinkedList;

    invoke-direct {v0}, Ljava/util/LinkedList;-><init>()V

    return-object v0

    .line 4
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Unknown list type: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p0, Lorg/greenrobot/essentials/collections/Multimap;->listType:Lorg/greenrobot/essentials/collections/Multimap$ListType;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 5
    :cond_1
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    return-object v0

    .line 6
    :cond_2
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    return-object v0
.end method
