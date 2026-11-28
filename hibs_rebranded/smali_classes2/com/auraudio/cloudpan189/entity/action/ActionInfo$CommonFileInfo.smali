.class public Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/cloudpan189/entity/action/ActionInfo;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "CommonFileInfo"
.end annotation


# instance fields
.field public blockList:Ljava/lang/String;

.field public cTime:J

.field public fsId:Ljava/lang/String;

.field public fullPath:Ljava/lang/String;

.field public hasSubFolder:Z

.field public isDir:Z

.field public mTime:J

.field public parentId:Ljava/lang/String;

.field public path:Ljava/lang/String;

.field public size:J


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;->path:Ljava/lang/String;

    .line 6
    .line 7
    const-wide/16 v1, 0x0

    .line 8
    .line 9
    iput-wide v1, p0, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;->mTime:J

    .line 10
    .line 11
    iput-wide v1, p0, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;->cTime:J

    .line 12
    .line 13
    iput-object v0, p0, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;->blockList:Ljava/lang/String;

    .line 14
    .line 15
    const-wide/16 v0, -0x1

    .line 16
    .line 17
    iput-wide v0, p0, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;->size:J

    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    iput-boolean v0, p0, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;->isDir:Z

    .line 21
    .line 22
    iput-boolean v0, p0, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;->hasSubFolder:Z

    .line 23
    .line 24
    return-void
.end method
