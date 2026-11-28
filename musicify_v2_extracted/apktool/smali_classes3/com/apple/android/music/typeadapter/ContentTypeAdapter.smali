.class public Lcom/apple/android/music/typeadapter/ContentTypeAdapter;
.super Lcom/google/gson/TypeAdapter;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/gson/TypeAdapter<",
        "Ljava/lang/Integer;",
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
.method public read(Lcom/google/gson/stream/JsonReader;)Ljava/lang/Integer;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 2
    invoke-static {p1}, Lcom/apple/android/music/typeadapter/TypeAdapterUtil;->nextOptionalString(Lcom/google/gson/stream/JsonReader;)Ljava/lang/String;

    const/4 p0, 0x0

    return-object p0
.end method

.method public bridge synthetic read(Lcom/google/gson/stream/JsonReader;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/typeadapter/ContentTypeAdapter;->read(Lcom/google/gson/stream/JsonReader;)Ljava/lang/Integer;

    move-result-object p0

    return-object p0
.end method

.method public write(Lcom/google/gson/stream/JsonWriter;Ljava/lang/Integer;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 2
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p0

    const/16 p2, 0xe

    if-eq p0, p2, :cond_6

    const/16 p2, 0x1e

    if-eq p0, p2, :cond_5

    const/16 p2, 0x21

    if-eq p0, p2, :cond_4

    const/16 p2, 0x25

    if-eq p0, p2, :cond_3

    const/16 p2, 0x2a

    if-eq p0, p2, :cond_2

    const/16 p2, 0x1a

    if-eq p0, p2, :cond_1

    const/16 p2, 0x1b

    if-eq p0, p2, :cond_0

    const-string p2, "album"

    packed-switch p0, :pswitch_data_0

    packed-switch p0, :pswitch_data_1

    const-string p2, ""

    goto :goto_0

    .line 3
    :pswitch_0
    const-string p2, "iTunesBrand"

    goto :goto_0

    .line 4
    :pswitch_1
    const-string p2, "brand"

    goto :goto_0

    .line 5
    :pswitch_2
    const-string p2, "activity"

    goto :goto_0

    .line 6
    :pswitch_3
    const-string p2, "radioStation"

    goto :goto_0

    .line 7
    :pswitch_4
    const-string p2, "artist"

    goto :goto_0

    .line 8
    :pswitch_5
    const-string p2, "playlist"

    goto :goto_0

    .line 9
    :pswitch_6
    const-string p2, "musicVideo"

    goto :goto_0

    .line 10
    :pswitch_7
    const-string p2, "song"

    goto :goto_0

    .line 11
    :cond_0
    const-string p2, "tvEpisode"

    goto :goto_0

    .line 12
    :cond_1
    const-string p2, "tvSeason"

    goto :goto_0

    .line 13
    :cond_2
    const-string p2, "uploadedAudio"

    goto :goto_0

    .line 14
    :cond_3
    const-string p2, "socialProfile"

    goto :goto_0

    .line 15
    :cond_4
    const-string p2, "showBrand"

    goto :goto_0

    .line 16
    :cond_5
    const-string p2, "movie"

    goto :goto_0

    .line 17
    :cond_6
    const-string p2, "uploadedVideo"

    .line 18
    :goto_0
    :pswitch_8
    invoke-virtual {p2}, Ljava/lang/String;->isEmpty()Z

    move-result p0

    if-eqz p0, :cond_7

    const/4 p2, 0x0

    .line 19
    :cond_7
    invoke-virtual {p1, p2}, Lcom/google/gson/stream/JsonWriter;->value(Ljava/lang/String;)Lcom/google/gson/stream/JsonWriter;

    return-void

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_7
        :pswitch_6
        :pswitch_8
        :pswitch_5
        :pswitch_8
        :pswitch_4
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0x9
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public bridge synthetic write(Lcom/google/gson/stream/JsonWriter;Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/typeadapter/ContentTypeAdapter;->write(Lcom/google/gson/stream/JsonWriter;Ljava/lang/Integer;)V

    return-void
.end method
