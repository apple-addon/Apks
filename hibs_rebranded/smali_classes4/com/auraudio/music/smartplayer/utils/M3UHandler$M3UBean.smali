.class public Lcom/auraudio/music/smartplayer/utils/M3UHandler$M3UBean;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/utils/M3UHandler;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "M3UBean"
.end annotation


# instance fields
.field public mList_SongFile:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;"
        }
    .end annotation
.end field

.field public mM3UFile:Ljava/io/File;

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/utils/M3UHandler;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/utils/M3UHandler;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/utils/M3UHandler$M3UBean;->this$0:Lcom/auraudio/music/smartplayer/utils/M3UHandler;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance p1, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/utils/M3UHandler$M3UBean;->mList_SongFile:Ljava/util/List;

    .line 12
    .line 13
    return-void
.end method
