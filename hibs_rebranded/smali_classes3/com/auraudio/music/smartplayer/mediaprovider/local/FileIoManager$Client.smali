.class Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Client;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "Client"
.end annotation


# instance fields
.field bTree:Lcom/auraudio/music/smartplayer/mediaprovider/local/BinaryTree$Node;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/smartplayer/mediaprovider/local/BinaryTree$Node<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$QueryElement;",
            ">;"
        }
    .end annotation
.end field

.field client:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;

.field path:Ljava/lang/String;

.field query:Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQuery;

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Client;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Client;->client:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;

    .line 7
    .line 8
    return-void
.end method

.method private createBTree(Ljava/util/Iterator;)Lcom/auraudio/music/smartplayer/mediaprovider/local/BinaryTree$Node;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Iterator<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$QueryElement;",
            ">;)",
            "Lcom/auraudio/music/smartplayer/mediaprovider/local/BinaryTree$Node<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$QueryElement;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    if-eqz v1, :cond_8

    .line 7
    .line 8
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$QueryElement;

    .line 13
    .line 14
    instance-of v2, v1, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$And;

    .line 15
    .line 16
    if-nez v2, :cond_6

    .line 17
    .line 18
    instance-of v2, v1, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$Or;

    .line 19
    .line 20
    if-eqz v2, :cond_0

    .line 21
    .line 22
    goto :goto_2

    .line 23
    :cond_0
    instance-of v2, v1, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$BeginGroup;

    .line 24
    .line 25
    if-eqz v2, :cond_2

    .line 26
    .line 27
    if-nez v0, :cond_1

    .line 28
    .line 29
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Client;->createBTree(Ljava/util/Iterator;)Lcom/auraudio/music/smartplayer/mediaprovider/local/BinaryTree$Node;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Client;->createBTree(Ljava/util/Iterator;)Lcom/auraudio/music/smartplayer/mediaprovider/local/BinaryTree$Node;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/BinaryTree$Node;->rightChild:Lcom/auraudio/music/smartplayer/mediaprovider/local/BinaryTree$Node;

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_2
    instance-of v2, v1, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$EndGroup;

    .line 42
    .line 43
    if-eqz v2, :cond_4

    .line 44
    .line 45
    if-eqz v0, :cond_3

    .line 46
    .line 47
    return-object v0

    .line 48
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 49
    .line 50
    const-string v0, "syntax error ! Got EndGroup with no front element."

    .line 51
    .line 52
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p1

    .line 56
    :cond_4
    new-instance v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/BinaryTree$Node;

    .line 57
    .line 58
    invoke-direct {v2, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/BinaryTree$Node;-><init>(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    if-nez v0, :cond_5

    .line 62
    .line 63
    :goto_1
    move-object v0, v2

    .line 64
    goto :goto_0

    .line 65
    :cond_5
    iput-object v2, v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/BinaryTree$Node;->rightChild:Lcom/auraudio/music/smartplayer/mediaprovider/local/BinaryTree$Node;

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_6
    :goto_2
    if-eqz v0, :cond_7

    .line 69
    .line 70
    new-instance v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/BinaryTree$Node;

    .line 71
    .line 72
    invoke-direct {v2, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/BinaryTree$Node;-><init>(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    iput-object v0, v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/BinaryTree$Node;->leftChild:Lcom/auraudio/music/smartplayer/mediaprovider/local/BinaryTree$Node;

    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_7
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 79
    .line 80
    const-string v0, "syntax error ! Got And or Or with no front element."

    .line 81
    .line 82
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    throw p1

    .line 86
    :cond_8
    return-object v0
.end method


# virtual methods
.method public match(Ljava/lang/Object;)Z
    .locals 0

    const/4 p1, 0x1

    return p1
.end method

.method public setPath(Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const-string p1, "tag-n setPath receive null path"

    .line 8
    .line 9
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Client;->path:Ljava/lang/String;

    .line 14
    .line 15
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_1

    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Client;->path:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Client;->path:Ljava/lang/String;

    .line 28
    .line 29
    :goto_0
    return-void
.end method

.method public setQuery(Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQuery;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Client;->query:Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQuery;

    .line 2
    .line 3
    :try_start_0
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->elements()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Client;->createBTree(Ljava/util/Iterator;)Lcom/auraudio/music/smartplayer/mediaprovider/local/BinaryTree$Node;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Client;->bTree:Lcom/auraudio/music/smartplayer/mediaprovider/local/BinaryTree$Node;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catch_0
    move-exception p1

    .line 23
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 24
    .line 25
    .line 26
    :goto_0
    return-void
.end method
