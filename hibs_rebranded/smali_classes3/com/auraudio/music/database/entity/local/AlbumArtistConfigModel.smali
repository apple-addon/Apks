.class public Lcom/auraudio/music/database/entity/local/AlbumArtistConfigModel;
.super Lcom/auraudio/music/database/entity/BaseModel;
.source "SourceFile"


# annotations
.annotation build Lio/objectbox/annotation/Entity;
.end annotation


# instance fields
.field public coverAudioPath:Ljava/lang/String;

.field public name:Ljava/lang/String;
    .annotation build LU9/n;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/database/entity/BaseModel;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
