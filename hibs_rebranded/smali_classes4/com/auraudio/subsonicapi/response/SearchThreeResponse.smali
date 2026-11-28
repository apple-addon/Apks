.class public Lcom/auraudio/subsonicapi/response/SearchThreeResponse;
.super Lcom/auraudio/subsonicapi/response/SubsonicResponse;
.source "SourceFile"


# instance fields
.field public searchResult:Lcom/auraudio/subsonicapi/entity/SearchThreeResult;
    .annotation runtime Lv3/x;
        value = "searchResult3"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/subsonicapi/response/SubsonicResponse;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/auraudio/subsonicapi/entity/SearchThreeResult;

    .line 5
    .line 6
    invoke-direct {v0}, Lcom/auraudio/subsonicapi/entity/SearchThreeResult;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/subsonicapi/response/SearchThreeResponse;->searchResult:Lcom/auraudio/subsonicapi/entity/SearchThreeResult;

    .line 10
    .line 11
    return-void
.end method
