.class public Lcom/apple/android/music/playback/model/RadioMediaItemCollection;
.super Lcom/apple/android/music/playback/model/RadioMediaItem;
.source "MusicApp"


# static fields
.field private static final TAG:Ljava/lang/String; = "RadioMediaItemCollection"


# instance fields
.field flavorToRadioMediaItemMap:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/playback/model/RadioMediaItem;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/playback/model/RadioMediaItem;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/apple/android/music/playback/model/RadioMediaItemCollection;->flavorToRadioMediaItemMap:Ljava/util/HashMap;

    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/playback/model/PlayerRadioStation;)V
    .locals 0

    .line 3
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/model/RadioMediaItem;-><init>(Lcom/apple/android/music/playback/model/PlayerRadioStation;)V

    .line 4
    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/playback/model/RadioMediaItemCollection;->flavorToRadioMediaItemMap:Ljava/util/HashMap;

    return-void
.end method


# virtual methods
.method public addRadioMediaItem(Lcom/apple/android/music/playback/model/RadioMediaItem;Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/RadioMediaItemCollection;->flavorToRadioMediaItemMap:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {p0, p2, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public getMediaItem([Ljava/lang/String;)Lcom/apple/android/music/playback/model/PlayerMediaItem;
    .locals 6

    .line 1
    array-length v0, p1

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    :goto_0
    if-ge v2, v0, :cond_2

    .line 5
    .line 6
    aget-object v3, p1, v2

    .line 7
    .line 8
    iget-object v4, p0, Lcom/apple/android/music/playback/model/RadioMediaItemCollection;->flavorToRadioMediaItemMap:Ljava/util/HashMap;

    .line 9
    .line 10
    invoke-virtual {v4}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    .line 11
    .line 12
    .line 13
    move-result-object v4

    .line 14
    invoke-interface {v4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 15
    .line 16
    .line 17
    move-result-object v4

    .line 18
    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    .line 20
    .line 21
    move-result v5

    .line 22
    if-eqz v5, :cond_1

    .line 23
    .line 24
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    check-cast v1, Ljava/util/Map$Entry;

    .line 29
    .line 30
    invoke-static {p1}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v5

    .line 37
    check-cast v5, Ljava/lang/String;

    .line 38
    .line 39
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v5

    .line 43
    check-cast v5, Ljava/lang/String;

    .line 44
    .line 45
    invoke-virtual {v5, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 46
    .line 47
    .line 48
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v5

    .line 52
    check-cast v5, Lcom/apple/android/music/playback/model/RadioMediaItem;

    .line 53
    .line 54
    invoke-virtual {v5}, Lcom/apple/android/music/playback/model/RadioMediaItem;->getStreamType()Lcom/apple/android/music/playback/model/PlayerRadioMediaItem$StreamType;

    .line 55
    .line 56
    .line 57
    move-result-object v5

    .line 58
    invoke-virtual {v5}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v5

    .line 65
    check-cast v5, Ljava/lang/String;

    .line 66
    .line 67
    invoke-virtual {v5, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 68
    .line 69
    .line 70
    move-result v5

    .line 71
    if-eqz v5, :cond_0

    .line 72
    .line 73
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    check-cast p0, Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 78
    .line 79
    return-object p0

    .line 80
    :cond_0
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    check-cast v1, Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_2
    return-object v1
.end method

.method public getMediaItemOfType(Lcom/apple/android/music/playback/model/PlayerRadioMediaItem$StreamType;)Lcom/apple/android/music/playback/model/PlayerMediaItem;
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/RadioMediaItemCollection;->flavorToRadioMediaItemMap:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Ljava/util/Map$Entry;

    .line 22
    .line 23
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    check-cast v1, Lcom/apple/android/music/playback/model/RadioMediaItem;

    .line 28
    .line 29
    invoke-virtual {v1}, Lcom/apple/android/music/playback/model/RadioMediaItem;->getStreamType()Lcom/apple/android/music/playback/model/PlayerRadioMediaItem$StreamType;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    if-ne v1, p1, :cond_0

    .line 34
    .line 35
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    check-cast p0, Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 40
    .line 41
    return-object p0

    .line 42
    :cond_1
    const/4 p0, 0x0

    .line 43
    return-object p0
.end method

.method public getTitle()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/model/RadioMediaItem;->mStoreItem:Lcom/apple/android/music/playback/model/StoreMediaItem;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/playback/model/StoreMediaItem;->getTitle()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/playback/model/RadioMediaItem;->mStoreItem:Lcom/apple/android/music/playback/model/StoreMediaItem;

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/playback/model/StoreMediaItem;->getTitle()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0

    .line 18
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/playback/model/RadioMediaItemCollection;->flavorToRadioMediaItemMap:Ljava/util/HashMap;

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_1

    .line 33
    .line 34
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    check-cast p0, Ljava/util/Map$Entry;

    .line 39
    .line 40
    invoke-interface {p0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    check-cast p0, Lcom/apple/android/music/playback/model/RadioMediaItem;

    .line 45
    .line 46
    invoke-virtual {p0}, Lcom/apple/android/music/playback/model/RadioMediaItem;->getTitle()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    return-object p0

    .line 51
    :cond_1
    invoke-super {p0}, Lcom/apple/android/music/playback/model/RadioMediaItem;->getTitle()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    return-object p0
.end method

.method public readExternal(Ljava/io/ObjectInput;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ClassNotFoundException;,
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/playback/model/RadioMediaItem;->readExternal(Ljava/io/ObjectInput;)V

    .line 2
    .line 3
    .line 4
    invoke-interface {p1}, Ljava/io/ObjectInput;->readObject()Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    check-cast p1, Ljava/util/HashMap;

    .line 9
    .line 10
    iput-object p1, p0, Lcom/apple/android/music/playback/model/RadioMediaItemCollection;->flavorToRadioMediaItemMap:Ljava/util/HashMap;

    .line 11
    .line 12
    return-void
.end method

.method public writeExternal(Ljava/io/ObjectOutput;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/playback/model/RadioMediaItem;->writeExternal(Ljava/io/ObjectOutput;)V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/playback/model/RadioMediaItemCollection;->flavorToRadioMediaItemMap:Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-interface {p1, p0}, Ljava/io/ObjectOutput;->writeObject(Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method
