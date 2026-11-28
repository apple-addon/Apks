.class public Lcom/auraudio/music/smartplayer/mediaprovider/query/Query$WhereContainer;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Cloneable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "WhereContainer"
.end annotation


# instance fields
.field protected mMyWhere:Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

.field private mWhereList:Ljava/util/LinkedList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/LinkedList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query$WhereContainer;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance p1, Ljava/util/LinkedList;

    .line 7
    .line 8
    invoke-direct {p1}, Ljava/util/LinkedList;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query$WhereContainer;->mWhereList:Ljava/util/LinkedList;

    .line 12
    .line 13
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/smartplayer/mediaprovider/query/Query$WhereContainer;)Ljava/util/LinkedList;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query$WhereContainer;->mWhereList:Ljava/util/LinkedList;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public addAndSetCurrentWhere(Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query$WhereContainer;->mWhereList:Ljava/util/LinkedList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/LinkedList;->push(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query$WhereContainer;->mMyWhere:Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 7
    .line 8
    return-void
.end method

.method public addWhere(Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query$WhereContainer;->mWhereList:Ljava/util/LinkedList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/LinkedList;->push(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query$WhereContainer;->mMyWhere:Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query$WhereContainer;->mMyWhere:Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public clone()Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .line 1
    invoke-super {p0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query$WhereContainer;

    .line 6
    .line 7
    new-instance v1, Ljava/util/LinkedList;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/util/LinkedList;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query$WhereContainer;->mWhereList:Ljava/util/LinkedList;

    .line 13
    .line 14
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query$WhereContainer;->mWhereList:Ljava/util/LinkedList;

    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/util/LinkedList;->clone()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Ljava/util/LinkedList;

    .line 21
    .line 22
    invoke-virtual {v1}, Ljava/util/AbstractCollection;->iterator()Ljava/util/Iterator;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-eqz v2, :cond_0

    .line 31
    .line 32
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    check-cast v2, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 37
    .line 38
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->clone()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    check-cast v2, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 43
    .line 44
    iget-object v3, v0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query$WhereContainer;->mWhereList:Ljava/util/LinkedList;

    .line 45
    .line 46
    invoke-virtual {v3, v2}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_0
    return-object v0
.end method

.method public currentWhere()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query$WhereContainer;->mMyWhere:Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 2
    .line 3
    return-object v0
.end method

.method public whereList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query$WhereContainer;->mWhereList:Ljava/util/LinkedList;

    .line 2
    .line 3
    return-object v0
.end method
