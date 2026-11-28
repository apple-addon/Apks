.class public Lcom/auraudio/music/dingfang/download/FileUtils$MenoryLocation;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/download/FileUtils;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "MenoryLocation"
.end annotation


# instance fields
.field public firtItemTop:I

.field public menory_location:I


# direct methods
.method public constructor <init>(II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/auraudio/music/dingfang/download/FileUtils$MenoryLocation;->menory_location:I

    .line 5
    .line 6
    iput p2, p0, Lcom/auraudio/music/dingfang/download/FileUtils$MenoryLocation;->firtItemTop:I

    .line 7
    .line 8
    return-void
.end method
