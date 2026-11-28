.class public Lcom/auraudio/subsonicapi/entity/Share;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public created:Ljava/util/Calendar;

.field public description:Ljava/lang/String;

.field public expires:Ljava/util/Calendar;

.field public id:Ljava/lang/String;

.field items:Ljava/util/List;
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

.field public lastVisited:Ljava/util/Calendar;

.field public url:Ljava/lang/String;

.field public username:Ljava/lang/String;

.field public visitCount:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, ""

    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/subsonicapi/entity/Share;->id:Ljava/lang/String;

    .line 7
    .line 8
    iput-object v0, p0, Lcom/auraudio/subsonicapi/entity/Share;->url:Ljava/lang/String;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/subsonicapi/entity/Share;->username:Ljava/lang/String;

    .line 11
    .line 12
    new-instance v0, Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lcom/auraudio/subsonicapi/entity/Share;->items:Ljava/util/List;

    .line 18
    .line 19
    return-void
.end method
