.class public Lcom/auraudio/subsonicapi/entity/JukeboxStatus;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public currentIndex:I

.field public gain:F

.field public playing:Z

.field playlistEntries:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;",
            ">;"
        }
    .end annotation

    .annotation runtime Lv3/x;
        value = "entry"
    .end annotation
.end field

.field public position:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/subsonicapi/entity/JukeboxStatus;->playlistEntries:Ljava/util/List;

    .line 10
    .line 11
    return-void
.end method
