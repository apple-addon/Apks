.class public Lcom/apple/android/music/model/LyricsResponse;
.super LZ6/c;
.source "MusicApp"


# instance fields
.field private id:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "id"
    .end annotation
.end field

.field private lyrics:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "lyrics"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LZ6/c;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public getId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/LyricsResponse;->id:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getLyrics()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/LyricsResponse;->lyrics:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
