.class public abstract Lcom/auraudio/music/database/entity/BaseModel;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Lio/objectbox/annotation/Entity;
.end annotation


# instance fields
.field public create_by:J

.field public created_at:J

.field public deleted_at:J

.field public enable:Z

.field public id:J
    .annotation build LU9/l;
    .end annotation
.end field

.field public remark:Ljava/lang/String;

.field public updated_at:J


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/database/entity/BaseModel;->enable:Z

    .line 6
    .line 7
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    iput-wide v0, p0, Lcom/auraudio/music/database/entity/BaseModel;->created_at:J

    .line 12
    .line 13
    return-void
.end method
