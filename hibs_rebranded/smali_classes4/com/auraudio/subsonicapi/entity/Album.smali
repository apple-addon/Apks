.class public Lcom/auraudio/subsonicapi/entity/Album;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# instance fields
.field public album:Ljava/lang/String;

.field public artist:Ljava/lang/String;

.field public artistId:Ljava/lang/String;

.field public coverArt:Ljava/lang/String;

.field public created:Ljava/util/Calendar;

.field public discNumber:Ljava/lang/String;

.field public duration:I

.field public genre:Ljava/lang/String;

.field public id:Ljava/lang/String;

.field public name:Ljava/lang/String;

.field public parent:Ljava/lang/String;

.field public playCount:I

.field public songCount:I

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

.field public starredDate:Ljava/lang/String;
    .annotation runtime Lv3/x;
        value = "starred"
    .end annotation
.end field

.field public title:Ljava/lang/String;

.field public year:I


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
    iput-object v0, p0, Lcom/auraudio/subsonicapi/entity/Album;->songList:Ljava/util/List;

    .line 10
    .line 11
    const-string v0, ""

    .line 12
    .line 13
    iput-object v0, p0, Lcom/auraudio/subsonicapi/entity/Album;->starredDate:Ljava/lang/String;

    .line 14
    .line 15
    return-void
.end method
