.class public Lcom/auraudio/music/database/entity/local/CueFile;
.super Lcom/auraudio/music/database/entity/BaseModel;
.source "SourceFile"


# annotations
.annotation build Lio/objectbox/annotation/Entity;
.end annotation


# instance fields
.field public expired_at:J

.field public path:Ljava/lang/String;
    .annotation build LU9/n;
    .end annotation

    .annotation build LU9/x;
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
