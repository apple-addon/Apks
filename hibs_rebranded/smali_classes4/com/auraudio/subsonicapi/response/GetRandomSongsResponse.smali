.class public Lcom/auraudio/subsonicapi/response/GetRandomSongsResponse;
.super Lcom/auraudio/subsonicapi/response/SubsonicResponse;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/subsonicapi/response/GetRandomSongsResponse$RandomSongsWrapper;
    }
.end annotation


# instance fields
.field public songsWrapper:Lcom/auraudio/subsonicapi/response/GetRandomSongsResponse$RandomSongsWrapper;
    .annotation runtime Lv3/x;
        value = "randomSongs"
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
    new-instance v0, Lcom/auraudio/subsonicapi/response/GetRandomSongsResponse$RandomSongsWrapper;

    .line 5
    .line 6
    invoke-direct {v0}, Lcom/auraudio/subsonicapi/response/GetRandomSongsResponse$RandomSongsWrapper;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/subsonicapi/response/GetRandomSongsResponse;->songsWrapper:Lcom/auraudio/subsonicapi/response/GetRandomSongsResponse$RandomSongsWrapper;

    .line 10
    .line 11
    return-void
.end method
