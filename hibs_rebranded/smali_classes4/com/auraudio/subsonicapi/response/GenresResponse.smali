.class public Lcom/auraudio/subsonicapi/response/GenresResponse;
.super Lcom/auraudio/subsonicapi/response/SubsonicResponse;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/subsonicapi/response/GenresResponse$GenresWrapper;
    }
.end annotation


# instance fields
.field public genresWrapper:Lcom/auraudio/subsonicapi/response/GenresResponse$GenresWrapper;
    .annotation runtime Lv3/x;
        value = "genres"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/subsonicapi/response/SubsonicResponse;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
