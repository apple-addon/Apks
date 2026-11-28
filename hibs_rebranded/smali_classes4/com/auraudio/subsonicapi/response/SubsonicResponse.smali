.class public Lcom/auraudio/subsonicapi/response/SubsonicResponse;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/subsonicapi/response/SubsonicResponse$Status;
    }
.end annotation

.annotation runtime Lv3/B;
    value = "subsonic-response"
.end annotation


# instance fields
.field public error:Lcom/auraudio/subsonicapi/SubsonicError;

.field public status:Lcom/auraudio/subsonicapi/response/SubsonicResponse$Status;

.field public version:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
