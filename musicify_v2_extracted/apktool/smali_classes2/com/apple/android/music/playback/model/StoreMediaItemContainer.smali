.class public final Lcom/apple/android/music/playback/model/StoreMediaItemContainer;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field private id:Ljava/lang/String;

.field items:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/model/StoreMediaItem;",
            ">;"
        }
    .end annotation
.end field

.field private type:I


# direct methods
.method public constructor <init>(ILjava/lang/String;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/model/StoreMediaItem;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/apple/android/music/playback/model/StoreMediaItemContainer;->type:I

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/playback/model/StoreMediaItemContainer;->id:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/playback/model/StoreMediaItemContainer;->items:Ljava/util/List;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public getId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/StoreMediaItemContainer;->id:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getItems()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/model/StoreMediaItem;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/StoreMediaItemContainer;->items:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public getType()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/model/StoreMediaItemContainer;->type:I

    .line 2
    .line 3
    return p0
.end method
