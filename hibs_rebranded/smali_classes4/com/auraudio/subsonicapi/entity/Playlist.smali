.class public Lcom/auraudio/subsonicapi/entity/Playlist;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public changed:Ljava/util/Calendar;

.field public comment:Ljava/lang/String;

.field public coverArt:Ljava/lang/String;

.field public created:Ljava/util/Calendar;

.field public duration:J

.field entriesList:Ljava/util/List;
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

.field public id:Ljava/lang/String;

.field public isPublic:Z
    .annotation runtime Lv3/x;
        value = "public"
    .end annotation
.end field

.field public name:Ljava/lang/String;

.field public owner:Ljava/lang/String;

.field public songCount:I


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
    iput-object v0, p0, Lcom/auraudio/subsonicapi/entity/Playlist;->entriesList:Ljava/util/List;

    .line 10
    .line 11
    return-void
.end method
