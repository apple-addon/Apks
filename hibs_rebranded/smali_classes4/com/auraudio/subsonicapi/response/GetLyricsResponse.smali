.class public Lcom/auraudio/subsonicapi/response/GetLyricsResponse;
.super Lcom/auraudio/subsonicapi/response/SubsonicResponse;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/subsonicapi/response/GetLyricsResponse$LyricsWrapper;
    }
.end annotation


# instance fields
.field public lyricsWrapper:Lcom/auraudio/subsonicapi/response/GetLyricsResponse$LyricsWrapper;
    .annotation runtime Lv3/x;
        value = "lyrics"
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
    new-instance v0, Lcom/auraudio/subsonicapi/response/GetLyricsResponse$LyricsWrapper;

    .line 5
    .line 6
    invoke-direct {v0}, Lcom/auraudio/subsonicapi/response/GetLyricsResponse$LyricsWrapper;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/subsonicapi/response/GetLyricsResponse;->lyricsWrapper:Lcom/auraudio/subsonicapi/response/GetLyricsResponse$LyricsWrapper;

    .line 10
    .line 11
    return-void
.end method
