.class public Lcom/hiby/music/sdk/MediaArtworkData;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public container:I

.field public offset:J

.field public parser:I

.field public size:I


# direct methods
.method public constructor <init>(IJII)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/hiby/music/sdk/MediaArtworkData;->size:I

    .line 5
    .line 6
    iput-wide p2, p0, Lcom/hiby/music/sdk/MediaArtworkData;->offset:J

    .line 7
    .line 8
    iput p4, p0, Lcom/hiby/music/sdk/MediaArtworkData;->container:I

    .line 9
    .line 10
    iput p5, p0, Lcom/hiby/music/sdk/MediaArtworkData;->parser:I

    .line 11
    .line 12
    return-void
.end method
