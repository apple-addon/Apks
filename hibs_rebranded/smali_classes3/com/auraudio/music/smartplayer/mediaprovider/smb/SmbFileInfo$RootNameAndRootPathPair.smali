.class public Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo$RootNameAndRootPathPair;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "RootNameAndRootPathPair"
.end annotation


# instance fields
.field public rootName:Ljava/lang/String;

.field public rootPath:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo$RootNameAndRootPathPair;->rootPath:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo$RootNameAndRootPathPair;->rootName:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method
