.class public Lcom/auraudio/subsonicapi/response/GetIndexesResponse;
.super Lcom/auraudio/subsonicapi/response/SubsonicResponse;
.source "SourceFile"


# instance fields
.field public indexes:Lcom/auraudio/subsonicapi/entity/Indexes;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/subsonicapi/response/SubsonicResponse;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/auraudio/subsonicapi/entity/Indexes;

    .line 5
    .line 6
    invoke-direct {v0}, Lcom/auraudio/subsonicapi/entity/Indexes;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/subsonicapi/response/GetIndexesResponse;->indexes:Lcom/auraudio/subsonicapi/entity/Indexes;

    .line 10
    .line 11
    return-void
.end method
