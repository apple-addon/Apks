.class final Lcom/apple/android/music/storeapi/model/content/ContentItemTypeAdapter;
.super Lcom/google/gson/TypeAdapter;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/gson/TypeAdapter<",
        "Lcom/apple/android/music/storeapi/model/content/ContentItem;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\u0008\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u001a\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u000c2\u0008\u0010\r\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\"\u0010\u0011\u001a\u0008\u0012\u0004\u0012\u0002H\u00120\u0001\"\u0004\u0008\u0000\u0010\u00122\u000c\u0010\u0013\u001a\u0008\u0012\u0004\u0012\u0002H\u00120\u0014H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0015"
    }
    d2 = {
        "Lcom/apple/android/music/storeapi/model/content/ContentItemTypeAdapter;",
        "Lcom/google/gson/TypeAdapter;",
        "Lcom/apple/android/music/storeapi/model/content/ContentItem;",
        "gson",
        "Lcom/google/gson/Gson;",
        "factory",
        "Lcom/google/gson/TypeAdapterFactory;",
        "<init>",
        "(Lcom/google/gson/Gson;Lcom/google/gson/TypeAdapterFactory;)V",
        "write",
        "",
        "out",
        "Lcom/google/gson/stream/JsonWriter;",
        "value",
        "read",
        "reader",
        "Lcom/google/gson/stream/JsonReader;",
        "getDelegateAdapter",
        "T",
        "clazz",
        "Ljava/lang/Class;",
        "StoreApi_musicRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final factory:Lcom/google/gson/TypeAdapterFactory;

.field private final gson:Lcom/google/gson/Gson;


# direct methods
.method public constructor <init>(Lcom/google/gson/Gson;Lcom/google/gson/TypeAdapterFactory;)V
    .locals 1

    .line 1
    const-string v0, "gson"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "factory"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Lcom/google/gson/TypeAdapter;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lcom/apple/android/music/storeapi/model/content/ContentItemTypeAdapter;->gson:Lcom/google/gson/Gson;

    .line 15
    .line 16
    iput-object p2, p0, Lcom/apple/android/music/storeapi/model/content/ContentItemTypeAdapter;->factory:Lcom/google/gson/TypeAdapterFactory;

    .line 17
    .line 18
    return-void
.end method

.method private final getDelegateAdapter(Ljava/lang/Class;)Lcom/google/gson/TypeAdapter;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;)",
            "Lcom/google/gson/TypeAdapter<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/storeapi/model/content/ContentItemTypeAdapter;->gson:Lcom/google/gson/Gson;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/content/ContentItemTypeAdapter;->factory:Lcom/google/gson/TypeAdapterFactory;

    .line 4
    .line 5
    invoke-static {p1}, Lcom/google/gson/reflect/TypeToken;->get(Ljava/lang/Class;)Lcom/google/gson/reflect/TypeToken;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {v0, p0, p1}, Lcom/google/gson/Gson;->getDelegateAdapter(Lcom/google/gson/TypeAdapterFactory;Lcom/google/gson/reflect/TypeToken;)Lcom/google/gson/TypeAdapter;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    const-string p1, "getDelegateAdapter(...)"

    .line 14
    .line 15
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-object p0
.end method


# virtual methods
.method public read(Lcom/google/gson/stream/JsonReader;)Lcom/apple/android/music/storeapi/model/content/ContentItem;
    .locals 2

    const-string v0, "reader"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/apple/android/music/storeapi/model/content/ContentItemTypeAdapter;->gson:Lcom/google/gson/Gson;

    const-class v1, Lcom/google/gson/JsonObject;

    invoke-virtual {v0, v1}, Lcom/google/gson/Gson;->getAdapter(Ljava/lang/Class;)Lcom/google/gson/TypeAdapter;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/google/gson/TypeAdapter;->read(Lcom/google/gson/stream/JsonReader;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/google/gson/JsonObject;

    const/4 v0, 0x0

    if-nez p1, :cond_0

    return-object v0

    .line 3
    :cond_0
    const-string v1, "kind"

    invoke-virtual {p1, v1}, Lcom/google/gson/JsonObject;->get(Ljava/lang/String;)Lcom/google/gson/JsonElement;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-virtual {v1}, Lcom/google/gson/JsonElement;->getAsString()Ljava/lang/String;

    move-result-object v0

    :cond_1
    if-eqz v0, :cond_6

    .line 4
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v1

    sparse-switch v1, :sswitch_data_0

    goto :goto_0

    :sswitch_0
    const-string v1, "playlist"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    goto :goto_0

    .line 5
    :cond_2
    const-class v0, Lcom/apple/android/music/storeapi/model/content/PlaylistItem;

    invoke-direct {p0, v0}, Lcom/apple/android/music/storeapi/model/content/ContentItemTypeAdapter;->getDelegateAdapter(Ljava/lang/Class;)Lcom/google/gson/TypeAdapter;

    move-result-object p0

    invoke-virtual {p0, p1}, Lcom/google/gson/TypeAdapter;->fromJsonTree(Lcom/google/gson/JsonElement;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/storeapi/model/content/ContentItem;

    return-object p0

    .line 6
    :sswitch_1
    const-string v1, "radioStation"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    goto :goto_0

    .line 7
    :cond_3
    const-class v0, Lcom/apple/android/music/storeapi/model/content/RadioStationItem;

    invoke-direct {p0, v0}, Lcom/apple/android/music/storeapi/model/content/ContentItemTypeAdapter;->getDelegateAdapter(Ljava/lang/Class;)Lcom/google/gson/TypeAdapter;

    move-result-object p0

    invoke-virtual {p0, p1}, Lcom/google/gson/TypeAdapter;->fromJsonTree(Lcom/google/gson/JsonElement;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/storeapi/model/content/ContentItem;

    return-object p0

    .line 8
    :sswitch_2
    const-string v1, "album"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4

    goto :goto_0

    .line 9
    :cond_4
    const-class v0, Lcom/apple/android/music/storeapi/model/content/AlbumItem;

    invoke-direct {p0, v0}, Lcom/apple/android/music/storeapi/model/content/ContentItemTypeAdapter;->getDelegateAdapter(Ljava/lang/Class;)Lcom/google/gson/TypeAdapter;

    move-result-object p0

    invoke-virtual {p0, p1}, Lcom/google/gson/TypeAdapter;->fromJsonTree(Lcom/google/gson/JsonElement;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/storeapi/model/content/ContentItem;

    return-object p0

    .line 10
    :sswitch_3
    const-string v1, "socialProfile"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_5

    goto :goto_0

    .line 11
    :cond_5
    const-class v0, Lcom/apple/android/music/storeapi/model/content/SocialProfileItem;

    invoke-direct {p0, v0}, Lcom/apple/android/music/storeapi/model/content/ContentItemTypeAdapter;->getDelegateAdapter(Ljava/lang/Class;)Lcom/google/gson/TypeAdapter;

    move-result-object p0

    invoke-virtual {p0, p1}, Lcom/google/gson/TypeAdapter;->fromJsonTree(Lcom/google/gson/JsonElement;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/storeapi/model/content/ContentItem;

    return-object p0

    .line 12
    :cond_6
    :goto_0
    const-class v0, Lcom/apple/android/music/storeapi/model/content/UnknownContentItem;

    invoke-direct {p0, v0}, Lcom/apple/android/music/storeapi/model/content/ContentItemTypeAdapter;->getDelegateAdapter(Ljava/lang/Class;)Lcom/google/gson/TypeAdapter;

    move-result-object p0

    invoke-virtual {p0, p1}, Lcom/google/gson/TypeAdapter;->fromJsonTree(Lcom/google/gson/JsonElement;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/storeapi/model/content/ContentItem;

    return-object p0

    :sswitch_data_0
    .sparse-switch
        -0x6cd8ba84 -> :sswitch_3
        0x5897e6f -> :sswitch_2
        0x114c24b9 -> :sswitch_1
        0x700681d2 -> :sswitch_0
    .end sparse-switch
.end method

.method public bridge synthetic read(Lcom/google/gson/stream/JsonReader;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/storeapi/model/content/ContentItemTypeAdapter;->read(Lcom/google/gson/stream/JsonReader;)Lcom/apple/android/music/storeapi/model/content/ContentItem;

    move-result-object p0

    return-object p0
.end method

.method public write(Lcom/google/gson/stream/JsonWriter;Lcom/apple/android/music/storeapi/model/content/ContentItem;)V
    .locals 1

    const-string v0, "out"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    instance-of v0, p2, Lcom/apple/android/music/storeapi/model/content/PlaylistItem;

    if-eqz v0, :cond_0

    const-class v0, Lcom/apple/android/music/storeapi/model/content/PlaylistItem;

    invoke-direct {p0, v0}, Lcom/apple/android/music/storeapi/model/content/ContentItemTypeAdapter;->getDelegateAdapter(Ljava/lang/Class;)Lcom/google/gson/TypeAdapter;

    move-result-object p0

    invoke-virtual {p0, p1, p2}, Lcom/google/gson/TypeAdapter;->write(Lcom/google/gson/stream/JsonWriter;Ljava/lang/Object;)V

    return-void

    .line 3
    :cond_0
    instance-of v0, p2, Lcom/apple/android/music/storeapi/model/content/SocialProfileItem;

    if-eqz v0, :cond_1

    const-class v0, Lcom/apple/android/music/storeapi/model/content/SocialProfileItem;

    invoke-direct {p0, v0}, Lcom/apple/android/music/storeapi/model/content/ContentItemTypeAdapter;->getDelegateAdapter(Ljava/lang/Class;)Lcom/google/gson/TypeAdapter;

    move-result-object p0

    invoke-virtual {p0, p1, p2}, Lcom/google/gson/TypeAdapter;->write(Lcom/google/gson/stream/JsonWriter;Ljava/lang/Object;)V

    return-void

    .line 4
    :cond_1
    instance-of v0, p2, Lcom/apple/android/music/storeapi/model/content/AlbumItem;

    if-eqz v0, :cond_2

    const-class v0, Lcom/apple/android/music/storeapi/model/content/AlbumItem;

    invoke-direct {p0, v0}, Lcom/apple/android/music/storeapi/model/content/ContentItemTypeAdapter;->getDelegateAdapter(Ljava/lang/Class;)Lcom/google/gson/TypeAdapter;

    move-result-object p0

    invoke-virtual {p0, p1, p2}, Lcom/google/gson/TypeAdapter;->write(Lcom/google/gson/stream/JsonWriter;Ljava/lang/Object;)V

    return-void

    .line 5
    :cond_2
    instance-of v0, p2, Lcom/apple/android/music/storeapi/model/content/RadioStationItem;

    if-eqz v0, :cond_3

    const-class v0, Lcom/apple/android/music/storeapi/model/content/RadioStationItem;

    invoke-direct {p0, v0}, Lcom/apple/android/music/storeapi/model/content/ContentItemTypeAdapter;->getDelegateAdapter(Ljava/lang/Class;)Lcom/google/gson/TypeAdapter;

    move-result-object p0

    invoke-virtual {p0, p1, p2}, Lcom/google/gson/TypeAdapter;->write(Lcom/google/gson/stream/JsonWriter;Ljava/lang/Object;)V

    return-void

    .line 6
    :cond_3
    instance-of v0, p2, Lcom/apple/android/music/storeapi/model/content/UnknownContentItem;

    if-eqz v0, :cond_4

    const-class v0, Lcom/apple/android/music/storeapi/model/content/UnknownContentItem;

    invoke-direct {p0, v0}, Lcom/apple/android/music/storeapi/model/content/ContentItemTypeAdapter;->getDelegateAdapter(Ljava/lang/Class;)Lcom/google/gson/TypeAdapter;

    move-result-object p0

    invoke-virtual {p0, p1, p2}, Lcom/google/gson/TypeAdapter;->write(Lcom/google/gson/stream/JsonWriter;Ljava/lang/Object;)V

    return-void

    :cond_4
    if-nez p2, :cond_5

    .line 7
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonWriter;->nullValue()Lcom/google/gson/stream/JsonWriter;

    return-void

    .line 8
    :cond_5
    new-instance p0, Lai/n;

    .line 9
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 10
    throw p0
.end method

.method public bridge synthetic write(Lcom/google/gson/stream/JsonWriter;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Lcom/apple/android/music/storeapi/model/content/ContentItem;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/storeapi/model/content/ContentItemTypeAdapter;->write(Lcom/google/gson/stream/JsonWriter;Lcom/apple/android/music/storeapi/model/content/ContentItem;)V

    return-void
.end method
