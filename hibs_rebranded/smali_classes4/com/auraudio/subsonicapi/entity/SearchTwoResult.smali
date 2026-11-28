.class public Lcom/auraudio/subsonicapi/entity/SearchTwoResult;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public albumList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/subsonicapi/entity/Album;",
            ">;"
        }
    .end annotation

    .annotation runtime Lv3/x;
        value = "album"
    .end annotation
.end field

.field public artistList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/subsonicapi/entity/Artist;",
            ">;"
        }
    .end annotation

    .annotation runtime Lv3/x;
        value = "artist"
    .end annotation
.end field

.field public songList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;",
            ">;"
        }
    .end annotation

    .annotation runtime Lv3/x;
        value = "song"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
