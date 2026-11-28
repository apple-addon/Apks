.class public Lcom/auraudio/music/smartplayer/utils/FileTool$FileLastModifiedWrapper;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Comparable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/utils/FileTool;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "FileLastModifiedWrapper"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/lang/Comparable<",
        "Lcom/auraudio/music/smartplayer/utils/FileTool$FileLastModifiedWrapper;",
        ">;"
    }
.end annotation


# instance fields
.field public final file:Ljava/io/File;

.field public final lastModified:J


# direct methods
.method public constructor <init>(Ljava/io/File;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/utils/FileTool$FileLastModifiedWrapper;->file:Ljava/io/File;

    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/io/File;->lastModified()J

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/utils/FileTool$FileLastModifiedWrapper;->lastModified:J

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public compareTo(Lcom/auraudio/music/smartplayer/utils/FileTool$FileLastModifiedWrapper;)I
    .locals 4

    .line 2
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/utils/FileTool$FileLastModifiedWrapper;->lastModified:J

    iget-wide v2, p1, Lcom/auraudio/music/smartplayer/utils/FileTool$FileLastModifiedWrapper;->lastModified:J

    invoke-static {v0, v1, v2, v3}, Ljava/lang/Long;->compare(JJ)I

    move-result p1

    neg-int p1, p1

    return p1
.end method

.method public bridge synthetic compareTo(Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Lcom/auraudio/music/smartplayer/utils/FileTool$FileLastModifiedWrapper;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/utils/FileTool$FileLastModifiedWrapper;->compareTo(Lcom/auraudio/music/smartplayer/utils/FileTool$FileLastModifiedWrapper;)I

    move-result p1

    return p1
.end method
