.class Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager$Client;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;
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

.field client:Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager$IQueryClient;

.field query:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQuery;

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager$IQueryClient;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager$Client;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager$Client;->client:Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager$IQueryClient;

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
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager$Client;->createBTree(Ljava/util/Iterator;)Lcom/auraudio/music/smartplayer/mediaprovider/local/BinaryTree$Node;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager$Client;->createBTree(Ljava/util/Iterator;)Lcom/auraudio/music/smartplayer/mediaprovider/local/BinaryTree$Node;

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
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager$Client;->query:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQuery;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->getDataClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-class v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    if-ne v0, v1, :cond_3

    .line 11
    .line 12
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager$Client;->bTree:Lcom/auraudio/music/smartplayer/mediaprovider/local/BinaryTree$Node;

    .line 17
    .line 18
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 19
    .line 20
    invoke-virtual {p0, v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager$Client;->matchAudioInfoResultByAudioItem(Lcom/auraudio/music/smartplayer/mediaprovider/local/BinaryTree$Node;Lcom/auraudio/music/smartplayer/meta/AudioItem;)Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    return p1

    .line 25
    :cond_0
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/meta/Album;

    .line 26
    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    return v2

    .line 30
    :cond_1
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/meta/Artist;

    .line 31
    .line 32
    if-eqz v0, :cond_2

    .line 33
    .line 34
    return v2

    .line 35
    :cond_2
    instance-of p1, p1, Lcom/auraudio/music/smartplayer/meta/Style;

    .line 36
    .line 37
    if-eqz p1, :cond_f

    .line 38
    .line 39
    return v2

    .line 40
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager$Client;->query:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQuery;

    .line 41
    .line 42
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->getDataClass()Ljava/lang/Class;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    const-class v1, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 47
    .line 48
    if-ne v0, v1, :cond_7

    .line 49
    .line 50
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 51
    .line 52
    if-eqz v0, :cond_4

    .line 53
    .line 54
    return v2

    .line 55
    :cond_4
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/meta/Album;

    .line 56
    .line 57
    if-eqz v0, :cond_5

    .line 58
    .line 59
    return v2

    .line 60
    :cond_5
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/meta/Artist;

    .line 61
    .line 62
    if-eqz v0, :cond_6

    .line 63
    .line 64
    return v2

    .line 65
    :cond_6
    instance-of p1, p1, Lcom/auraudio/music/smartplayer/meta/Style;

    .line 66
    .line 67
    if-eqz p1, :cond_f

    .line 68
    .line 69
    return v2

    .line 70
    :cond_7
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager$Client;->query:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQuery;

    .line 71
    .line 72
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->getDataClass()Ljava/lang/Class;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    const-class v1, Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo;

    .line 77
    .line 78
    if-ne v0, v1, :cond_b

    .line 79
    .line 80
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 81
    .line 82
    if-eqz v0, :cond_8

    .line 83
    .line 84
    return v2

    .line 85
    :cond_8
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/meta/Album;

    .line 86
    .line 87
    if-eqz v0, :cond_9

    .line 88
    .line 89
    return v2

    .line 90
    :cond_9
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/meta/Artist;

    .line 91
    .line 92
    if-eqz v0, :cond_a

    .line 93
    .line 94
    return v2

    .line 95
    :cond_a
    instance-of p1, p1, Lcom/auraudio/music/smartplayer/meta/Style;

    .line 96
    .line 97
    if-eqz p1, :cond_f

    .line 98
    .line 99
    return v2

    .line 100
    :cond_b
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager$Client;->query:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQuery;

    .line 101
    .line 102
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->getDataClass()Ljava/lang/Class;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    const-class v1, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;

    .line 107
    .line 108
    if-ne v0, v1, :cond_f

    .line 109
    .line 110
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 111
    .line 112
    if-eqz v0, :cond_c

    .line 113
    .line 114
    return v2

    .line 115
    :cond_c
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/meta/Album;

    .line 116
    .line 117
    if-eqz v0, :cond_d

    .line 118
    .line 119
    return v2

    .line 120
    :cond_d
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/meta/Artist;

    .line 121
    .line 122
    if-eqz v0, :cond_e

    .line 123
    .line 124
    return v2

    .line 125
    :cond_e
    instance-of p1, p1, Lcom/auraudio/music/smartplayer/meta/Style;

    .line 126
    .line 127
    if-eqz p1, :cond_f

    .line 128
    .line 129
    return v2

    .line 130
    :cond_f
    const/4 p1, 0x0

    .line 131
    return p1
.end method

.method public matchAudioInfoResultByAudioItem(Lcom/auraudio/music/smartplayer/mediaprovider/local/BinaryTree$Node;Lcom/auraudio/music/smartplayer/meta/AudioItem;)Z
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/mediaprovider/local/BinaryTree$Node<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$QueryElement;",
            ">;",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ")Z"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    iget-object v1, p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/BinaryTree$Node;->data:Ljava/lang/Object;

    .line 6
    .line 7
    instance-of v2, v1, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$EqualsTo;

    .line 8
    .line 9
    if-eqz v2, :cond_1

    .line 10
    .line 11
    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$EqualsTo;

    .line 12
    .line 13
    invoke-virtual {p0, v1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager$Client;->matchAudioInfoResultByAudioItemAndEqualTo(Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$EqualsTo;Lcom/auraudio/music/smartplayer/meta/AudioItem;)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    return p1

    .line 18
    :cond_1
    instance-of v2, v1, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$Contains;

    .line 19
    .line 20
    if-eqz v2, :cond_2

    .line 21
    .line 22
    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$Contains;

    .line 23
    .line 24
    invoke-virtual {p0, v1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager$Client;->matchAudioInfoResultByAudioItemAndContains(Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$Contains;Lcom/auraudio/music/smartplayer/meta/AudioItem;)Z

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    return p1

    .line 29
    :cond_2
    instance-of v2, v1, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$GreaterThan;

    .line 30
    .line 31
    if-eqz v2, :cond_3

    .line 32
    .line 33
    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$GreaterThan;

    .line 34
    .line 35
    invoke-virtual {p0, v1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager$Client;->matchAudioInfoResultByAudioItemAndGreaterThan(Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$GreaterThan;Lcom/auraudio/music/smartplayer/meta/AudioItem;)Z

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    return p1

    .line 40
    :cond_3
    instance-of v2, v1, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$LessThan;

    .line 41
    .line 42
    if-eqz v2, :cond_4

    .line 43
    .line 44
    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$LessThan;

    .line 45
    .line 46
    invoke-virtual {p0, v1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager$Client;->matchAudioInfoResultByAudioItemAndLessThan(Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$LessThan;Lcom/auraudio/music/smartplayer/meta/AudioItem;)Z

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    return p1

    .line 51
    :cond_4
    instance-of v1, v1, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$Between;

    .line 52
    .line 53
    if-eqz v1, :cond_5

    .line 54
    .line 55
    const/4 p1, 0x0

    .line 56
    return p1

    .line 57
    :cond_5
    iget-object v1, p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/BinaryTree$Node;->leftChild:Lcom/auraudio/music/smartplayer/mediaprovider/local/BinaryTree$Node;

    .line 58
    .line 59
    invoke-virtual {p0, v1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager$Client;->matchAudioInfoResultByAudioItem(Lcom/auraudio/music/smartplayer/mediaprovider/local/BinaryTree$Node;Lcom/auraudio/music/smartplayer/meta/AudioItem;)Z

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    if-eqz v1, :cond_6

    .line 64
    .line 65
    iget-object v1, p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/BinaryTree$Node;->data:Ljava/lang/Object;

    .line 66
    .line 67
    instance-of v1, v1, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$Or;

    .line 68
    .line 69
    if-eqz v1, :cond_6

    .line 70
    .line 71
    return v0

    .line 72
    :cond_6
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/BinaryTree$Node;->rightChild:Lcom/auraudio/music/smartplayer/mediaprovider/local/BinaryTree$Node;

    .line 73
    .line 74
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager$Client;->matchAudioInfoResultByAudioItem(Lcom/auraudio/music/smartplayer/mediaprovider/local/BinaryTree$Node;Lcom/auraudio/music/smartplayer/meta/AudioItem;)Z

    .line 75
    .line 76
    .line 77
    move-result p1

    .line 78
    return p1
.end method

.method public matchAudioInfoResultByAudioItemAndContains(Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$Contains;Lcom/auraudio/music/smartplayer/meta/AudioItem;)Z
    .locals 3

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->key()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "Album"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x1

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget-object v0, p2, Lcom/auraudio/music/smartplayer/meta/AudioItem;->album:Ljava/lang/String;

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->value()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    check-cast v2, Ljava/lang/String;

    .line 23
    .line 24
    invoke-virtual {v0, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->key()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    const-string v2, "Artist"

    .line 36
    .line 37
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-eqz v0, :cond_1

    .line 42
    .line 43
    iget-object v0, p2, Lcom/auraudio/music/smartplayer/meta/AudioItem;->artist:Ljava/lang/String;

    .line 44
    .line 45
    if-eqz v0, :cond_1

    .line 46
    .line 47
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->value()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    check-cast v2, Ljava/lang/String;

    .line 52
    .line 53
    invoke-virtual {v0, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    if-eqz v0, :cond_1

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->key()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    const-string v2, "Style"

    .line 65
    .line 66
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    if-eqz v0, :cond_2

    .line 71
    .line 72
    iget-object v0, p2, Lcom/auraudio/music/smartplayer/meta/AudioItem;->style:Ljava/lang/String;

    .line 73
    .line 74
    if-eqz v0, :cond_2

    .line 75
    .line 76
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->value()Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    check-cast v2, Ljava/lang/String;

    .line 81
    .line 82
    invoke-virtual {v0, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 83
    .line 84
    .line 85
    move-result v0

    .line 86
    if-eqz v0, :cond_2

    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_2
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->key()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    const-string v2, "Path"

    .line 94
    .line 95
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    move-result v0

    .line 99
    if-eqz v0, :cond_3

    .line 100
    .line 101
    iget-object p2, p2, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 102
    .line 103
    if-eqz p2, :cond_3

    .line 104
    .line 105
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->value()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    check-cast p1, Ljava/lang/String;

    .line 110
    .line 111
    invoke-virtual {p2, p1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 112
    .line 113
    .line 114
    move-result p1

    .line 115
    if-eqz p1, :cond_3

    .line 116
    .line 117
    goto :goto_0

    .line 118
    :cond_3
    const/4 v1, 0x0

    .line 119
    :goto_0
    return v1
.end method

.method public matchAudioInfoResultByAudioItemAndEqualTo(Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$EqualsTo;Lcom/auraudio/music/smartplayer/meta/AudioItem;)Z
    .locals 3

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->key()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "Album"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x1

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget-object v0, p2, Lcom/auraudio/music/smartplayer/meta/AudioItem;->album:Ljava/lang/String;

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->value()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/meta/AudioItem;->album:Ljava/lang/String;

    .line 23
    .line 24
    invoke-virtual {v0, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->key()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    const-string v2, "Artist"

    .line 36
    .line 37
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-eqz v0, :cond_1

    .line 42
    .line 43
    iget-object v0, p2, Lcom/auraudio/music/smartplayer/meta/AudioItem;->artist:Ljava/lang/String;

    .line 44
    .line 45
    if-eqz v0, :cond_1

    .line 46
    .line 47
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->value()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/meta/AudioItem;->artist:Ljava/lang/String;

    .line 52
    .line 53
    invoke-virtual {v0, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    if-eqz v0, :cond_1

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->key()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    const-string v2, "Style"

    .line 65
    .line 66
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    if-eqz v0, :cond_2

    .line 71
    .line 72
    iget-object v0, p2, Lcom/auraudio/music/smartplayer/meta/AudioItem;->style:Ljava/lang/String;

    .line 73
    .line 74
    if-eqz v0, :cond_2

    .line 75
    .line 76
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->value()Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/meta/AudioItem;->style:Ljava/lang/String;

    .line 81
    .line 82
    invoke-virtual {v0, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v0

    .line 86
    if-eqz v0, :cond_2

    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_2
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->key()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    const-string v2, "Path"

    .line 94
    .line 95
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    move-result v0

    .line 99
    if-eqz v0, :cond_3

    .line 100
    .line 101
    iget-object v0, p2, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 102
    .line 103
    if-eqz v0, :cond_3

    .line 104
    .line 105
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->value()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    iget-object p2, p2, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 110
    .line 111
    invoke-virtual {p1, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    move-result p1

    .line 115
    if-eqz p1, :cond_3

    .line 116
    .line 117
    goto :goto_0

    .line 118
    :cond_3
    const/4 v1, 0x0

    .line 119
    :goto_0
    return v1
.end method

.method public matchAudioInfoResultByAudioItemAndGreaterThan(Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$GreaterThan;Lcom/auraudio/music/smartplayer/meta/AudioItem;)Z
    .locals 6

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->key()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "Length"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x1

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget v0, p2, Lcom/auraudio/music/smartplayer/meta/AudioItem;->length:I

    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->value()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    check-cast v2, Ljava/lang/Integer;

    .line 21
    .line 22
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-le v0, v2, :cond_0

    .line 27
    .line 28
    goto/16 :goto_0

    .line 29
    .line 30
    :cond_0
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->key()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    const-string v2, "Size"

    .line 35
    .line 36
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_1

    .line 41
    .line 42
    iget-wide v2, p2, Lcom/auraudio/music/smartplayer/meta/AudioItem;->size:J

    .line 43
    .line 44
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->value()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    check-cast v0, Ljava/lang/Long;

    .line 49
    .line 50
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 51
    .line 52
    .line 53
    move-result-wide v4

    .line 54
    cmp-long v0, v2, v4

    .line 55
    .line 56
    if-lez v0, :cond_1

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->key()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    const-string v2, "SampleRate"

    .line 64
    .line 65
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    if-eqz v0, :cond_2

    .line 70
    .line 71
    iget-wide v2, p2, Lcom/auraudio/music/smartplayer/meta/AudioItem;->bitRate:J

    .line 72
    .line 73
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->value()Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    check-cast v0, Ljava/lang/Long;

    .line 78
    .line 79
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 80
    .line 81
    .line 82
    move-result-wide v4

    .line 83
    cmp-long v0, v2, v4

    .line 84
    .line 85
    if-lez v0, :cond_2

    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_2
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->key()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    const-string v2, "SampleSize"

    .line 93
    .line 94
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    if-eqz v0, :cond_3

    .line 99
    .line 100
    iget v0, p2, Lcom/auraudio/music/smartplayer/meta/AudioItem;->sampleSize:I

    .line 101
    .line 102
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->value()Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object v2

    .line 106
    check-cast v2, Ljava/lang/Integer;

    .line 107
    .line 108
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 109
    .line 110
    .line 111
    move-result v2

    .line 112
    if-le v0, v2, :cond_3

    .line 113
    .line 114
    goto :goto_0

    .line 115
    :cond_3
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->key()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    const-string v2, "Channel"

    .line 120
    .line 121
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    move-result v0

    .line 125
    if-eqz v0, :cond_4

    .line 126
    .line 127
    iget p2, p2, Lcom/auraudio/music/smartplayer/meta/AudioItem;->channel:I

    .line 128
    .line 129
    int-to-long v2, p2

    .line 130
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->value()Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    check-cast p1, Ljava/lang/Long;

    .line 135
    .line 136
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 137
    .line 138
    .line 139
    move-result-wide p1

    .line 140
    cmp-long v0, v2, p1

    .line 141
    .line 142
    if-lez v0, :cond_4

    .line 143
    .line 144
    goto :goto_0

    .line 145
    :cond_4
    const/4 v1, 0x0

    .line 146
    :goto_0
    return v1
.end method

.method public matchAudioInfoResultByAudioItemAndLessThan(Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$LessThan;Lcom/auraudio/music/smartplayer/meta/AudioItem;)Z
    .locals 6

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->key()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "Length"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x1

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget v0, p2, Lcom/auraudio/music/smartplayer/meta/AudioItem;->length:I

    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->value()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    check-cast v2, Ljava/lang/Integer;

    .line 21
    .line 22
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-ge v0, v2, :cond_0

    .line 27
    .line 28
    goto/16 :goto_0

    .line 29
    .line 30
    :cond_0
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->key()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    const-string v2, "Size"

    .line 35
    .line 36
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_1

    .line 41
    .line 42
    iget-wide v2, p2, Lcom/auraudio/music/smartplayer/meta/AudioItem;->size:J

    .line 43
    .line 44
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->value()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    check-cast v0, Ljava/lang/Long;

    .line 49
    .line 50
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 51
    .line 52
    .line 53
    move-result-wide v4

    .line 54
    cmp-long v0, v2, v4

    .line 55
    .line 56
    if-gez v0, :cond_1

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->key()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    const-string v2, "SampleRate"

    .line 64
    .line 65
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    if-eqz v0, :cond_2

    .line 70
    .line 71
    iget-wide v2, p2, Lcom/auraudio/music/smartplayer/meta/AudioItem;->bitRate:J

    .line 72
    .line 73
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->value()Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    check-cast v0, Ljava/lang/Long;

    .line 78
    .line 79
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 80
    .line 81
    .line 82
    move-result-wide v4

    .line 83
    cmp-long v0, v2, v4

    .line 84
    .line 85
    if-gez v0, :cond_2

    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_2
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->key()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    const-string v2, "SampleSize"

    .line 93
    .line 94
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    if-eqz v0, :cond_3

    .line 99
    .line 100
    iget v0, p2, Lcom/auraudio/music/smartplayer/meta/AudioItem;->sampleSize:I

    .line 101
    .line 102
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->value()Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object v2

    .line 106
    check-cast v2, Ljava/lang/Integer;

    .line 107
    .line 108
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 109
    .line 110
    .line 111
    move-result v2

    .line 112
    if-ge v0, v2, :cond_3

    .line 113
    .line 114
    goto :goto_0

    .line 115
    :cond_3
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->key()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    const-string v2, "Channel"

    .line 120
    .line 121
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    move-result v0

    .line 125
    if-eqz v0, :cond_4

    .line 126
    .line 127
    iget p2, p2, Lcom/auraudio/music/smartplayer/meta/AudioItem;->channel:I

    .line 128
    .line 129
    int-to-long v2, p2

    .line 130
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->value()Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    check-cast p1, Ljava/lang/Long;

    .line 135
    .line 136
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 137
    .line 138
    .line 139
    move-result-wide p1

    .line 140
    cmp-long v0, v2, p1

    .line 141
    .line 142
    if-gez v0, :cond_4

    .line 143
    .line 144
    goto :goto_0

    .line 145
    :cond_4
    const/4 v1, 0x0

    .line 146
    :goto_0
    return v1
.end method

.method public setQuery(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQuery;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager$Client;->query:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQuery;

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
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager$Client;->createBTree(Ljava/util/Iterator;)Lcom/auraudio/music/smartplayer/mediaprovider/local/BinaryTree$Node;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager$Client;->bTree:Lcom/auraudio/music/smartplayer/mediaprovider/local/BinaryTree$Node;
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
