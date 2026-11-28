.class public Lcom/apple/android/music/typeadapter/ConnectPostDataTypeAdapter;
.super Lcom/google/gson/TypeAdapter;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/gson/TypeAdapter<",
        "[",
        "Lcom/apple/android/music/model/ConnectPost;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/google/gson/TypeAdapter;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public bridge synthetic read(Lcom/google/gson/stream/JsonReader;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/typeadapter/ConnectPostDataTypeAdapter;->read(Lcom/google/gson/stream/JsonReader;)[Lcom/apple/android/music/model/ConnectPost;

    move-result-object p0

    return-object p0
.end method

.method public read(Lcom/google/gson/stream/JsonReader;)[Lcom/apple/android/music/model/ConnectPost;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    const/4 p0, 0x0

    .line 2
    new-array p0, p0, [Lcom/apple/android/music/model/ConnectPost;

    return-object p0
.end method

.method public bridge synthetic write(Lcom/google/gson/stream/JsonWriter;Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 2
    check-cast p2, [Lcom/apple/android/music/model/ConnectPost;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/typeadapter/ConnectPostDataTypeAdapter;->write(Lcom/google/gson/stream/JsonWriter;[Lcom/apple/android/music/model/ConnectPost;)V

    return-void
.end method

.method public write(Lcom/google/gson/stream/JsonWriter;[Lcom/apple/android/music/model/ConnectPost;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    return-void
.end method
