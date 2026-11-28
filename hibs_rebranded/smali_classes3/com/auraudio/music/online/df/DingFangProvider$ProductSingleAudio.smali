.class public Lcom/auraudio/music/online/df/DingFangProvider$ProductSingleAudio;
.super Lcom/auraudio/music/online/df/DingFangProvider$Product_AlbumOrSingleMusic;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/online/df/DingFangProvider;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "ProductSingleAudio"
.end annotation


# direct methods
.method public constructor <init>(JJ)V
    .locals 7

    .line 1
    const-wide/16 v1, 0x5

    .line 2
    .line 3
    move-object v0, p0

    .line 4
    move-wide v3, p3

    .line 5
    move-wide v5, p1

    .line 6
    invoke-direct/range {v0 .. v6}, Lcom/auraudio/music/online/df/DingFangProvider$Product_AlbumOrSingleMusic;-><init>(JJJ)V

    .line 7
    .line 8
    .line 9
    return-void
.end method
