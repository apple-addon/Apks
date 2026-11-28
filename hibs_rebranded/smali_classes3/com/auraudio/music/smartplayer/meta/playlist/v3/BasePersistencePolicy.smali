.class public abstract Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/meta/playlist/v3/IPersistencePolicy;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy$CompareCallback;,
        Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy$MyHandler;,
        Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy$CallbackWrapper;
    }
.end annotation


# static fields
.field protected static final DEFAULT_PRIORITY:I = 0x64

.field protected static final MSG_ON_ADD:I = 0x1

.field protected static final MSG_ON_CLEAR:I = 0x5

.field protected static final MSG_ON_INSERTED:I = 0x4

.field protected static final MSG_ON_MOVE:I = 0x3

.field protected static final MSG_ON_REMOVE:I = 0x2

.field private static final logger:Lorg/apache/log4j/Logger;


# instance fields
.field protected mCompareCallback:Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy$CompareCallback;

.field protected mH:Landroid/os/Handler;

.field protected mName2Callback:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy$CallbackWrapper;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy;->mName2Callback:Ljava/util/HashMap;

    .line 10
    .line 11
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy$CompareCallback;

    .line 12
    .line 13
    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy$CompareCallback;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy;)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy;->mCompareCallback:Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy$CompareCallback;

    .line 17
    .line 18
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy$MyHandler;

    .line 19
    .line 20
    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy$MyHandler;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy;)V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy;->mH:Landroid/os/Handler;

    .line 24
    .line 25
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy;->notifyOnAdd(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$100(Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy;->notifyOnRemove(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$200(Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy;->notifyOnMove(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$300(Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy;->notifyOnInserted(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$400(Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy;->notifyOnClear(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private notifyOnAdd(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy;->mName2Callback:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList;

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    :goto_0
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList;->size()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-ge v0, v1, :cond_1

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList;->get(I)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy$CallbackWrapper;

    .line 21
    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    iget-object v1, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy$CallbackWrapper;->callback:Lcom/auraudio/music/smartplayer/meta/playlist/v3/ContentChangedCallback;

    .line 25
    .line 26
    if-eqz v1, :cond_0

    .line 27
    .line 28
    invoke-interface {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/ContentChangedCallback;->onAdd()V

    .line 29
    .line 30
    .line 31
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    return-void
.end method

.method private notifyOnClear(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy;->mName2Callback:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList;

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    :goto_0
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList;->size()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-ge v0, v1, :cond_1

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList;->get(I)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy$CallbackWrapper;

    .line 21
    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    iget-object v1, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy$CallbackWrapper;->callback:Lcom/auraudio/music/smartplayer/meta/playlist/v3/ContentChangedCallback;

    .line 25
    .line 26
    if-eqz v1, :cond_0

    .line 27
    .line 28
    invoke-interface {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/ContentChangedCallback;->onClear()V

    .line 29
    .line 30
    .line 31
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    return-void
.end method

.method private notifyOnInserted(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy;->mName2Callback:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList;

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    :goto_0
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList;->size()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-ge v0, v1, :cond_1

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList;->get(I)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy$CallbackWrapper;

    .line 21
    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    iget-object v1, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy$CallbackWrapper;->callback:Lcom/auraudio/music/smartplayer/meta/playlist/v3/ContentChangedCallback;

    .line 25
    .line 26
    if-eqz v1, :cond_0

    .line 27
    .line 28
    invoke-interface {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/ContentChangedCallback;->onInserted()V

    .line 29
    .line 30
    .line 31
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    return-void
.end method

.method private notifyOnMove(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy;->mName2Callback:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList;

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    :goto_0
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList;->size()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-ge v0, v1, :cond_1

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList;->get(I)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy$CallbackWrapper;

    .line 21
    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    iget-object v1, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy$CallbackWrapper;->callback:Lcom/auraudio/music/smartplayer/meta/playlist/v3/ContentChangedCallback;

    .line 25
    .line 26
    if-eqz v1, :cond_0

    .line 27
    .line 28
    invoke-interface {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/ContentChangedCallback;->onMove()V

    .line 29
    .line 30
    .line 31
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    return-void
.end method

.method private notifyOnRemove(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy;->mName2Callback:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList;

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    :goto_0
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList;->size()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-ge v0, v1, :cond_1

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList;->get(I)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy$CallbackWrapper;

    .line 21
    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    iget-object v1, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy$CallbackWrapper;->callback:Lcom/auraudio/music/smartplayer/meta/playlist/v3/ContentChangedCallback;

    .line 25
    .line 26
    if-eqz v1, :cond_0

    .line 27
    .line 28
    invoke-interface {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/ContentChangedCallback;->onRemove()V

    .line 29
    .line 30
    .line 31
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    return-void
.end method


# virtual methods
.method public registerContentChangedCallback(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v3/ContentChangedCallback;)V
    .locals 1

    const/16 v0, 0x64

    .line 1
    invoke-virtual {p0, p1, p2, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy;->registerContentChangedCallback(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v3/ContentChangedCallback;I)V

    return-void
.end method

.method public registerContentChangedCallback(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v3/ContentChangedCallback;I)V
    .locals 3

    if-eqz p1, :cond_2

    if-nez p2, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy;->mName2Callback:Ljava/util/HashMap;

    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList;

    if-nez v0, :cond_1

    .line 3
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList;

    const-class v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy$CallbackWrapper;

    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy;->mCompareCallback:Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy$CompareCallback;

    invoke-direct {v0, v1, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList;-><init>(Ljava/lang/Class;Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList$Callback;)V

    .line 4
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy;->mName2Callback:Ljava/util/HashMap;

    invoke-virtual {v1, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    :cond_1
    new-instance v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy$CallbackWrapper;

    invoke-direct {v1, p0, p1, p2, p3}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy$CallbackWrapper;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy;Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v3/ContentChangedCallback;I)V

    .line 6
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList;->add(Ljava/lang/Object;)I

    return-void

    .line 7
    :cond_2
    :goto_0
    sget-object p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy;->logger:Lorg/apache/log4j/Logger;

    const-string p2, "registerContentChangedCallback invalid param."

    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    return-void
.end method

.method public unregisterContentChangedCallback(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v3/ContentChangedCallback;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy;->mName2Callback:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList;

    .line 8
    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList;->size()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-ge v0, v1, :cond_3

    .line 18
    .line 19
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList;->get(I)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    check-cast v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy$CallbackWrapper;

    .line 24
    .line 25
    if-nez v1, :cond_1

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_1
    iget-object v2, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/BasePersistencePolicy$CallbackWrapper;->callback:Lcom/auraudio/music/smartplayer/meta/playlist/v3/ContentChangedCallback;

    .line 29
    .line 30
    if-ne v2, p2, :cond_2

    .line 31
    .line 32
    goto :goto_2

    .line 33
    :cond_2
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_3
    const/4 v1, 0x0

    .line 37
    :goto_2
    if-eqz v1, :cond_4

    .line 38
    .line 39
    invoke-virtual {p1, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SortedList;->remove(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    :cond_4
    return-void
.end method
