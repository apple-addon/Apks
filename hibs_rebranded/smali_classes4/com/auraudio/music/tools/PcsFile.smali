.class public Lcom/auraudio/music/tools/PcsFile;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public isDisrectory:Z

.field public pCommonFileInfo:Lcom/baidu/pcs/BaiduPCSActionInfo$PCSCommonFileInfo;


# direct methods
.method public constructor <init>(ZLcom/baidu/pcs/BaiduPCSActionInfo$PCSCommonFileInfo;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lcom/auraudio/music/tools/PcsFile;->isDisrectory:Z

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/tools/PcsFile;->pCommonFileInfo:Lcom/baidu/pcs/BaiduPCSActionInfo$PCSCommonFileInfo;

    .line 7
    .line 8
    return-void
.end method
