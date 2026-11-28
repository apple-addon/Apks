.class public Lcom/auraudio/subsonicapi/response/GetPodcastsResponse$PodcastChannelWrapper;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/subsonicapi/response/GetPodcastsResponse;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "PodcastChannelWrapper"
.end annotation


# instance fields
.field public channelsList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/subsonicapi/entity/PodcastChannel;",
            ">;"
        }
    .end annotation

    .annotation runtime Lv3/x;
        value = "channel"
    .end annotation
.end field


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
