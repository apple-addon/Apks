.class public Lcom/apple/android/music/figarometrics/events/PageRenderEvent$BlockingData;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/figarometrics/events/PageRenderEvent;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "BlockingData"
.end annotation


# instance fields
.field isResponseCached:Z

.field parseEndTime:J

.field parseStartTime:J

.field requestStartTime:J

.field responseEndTime:J

.field responseStartTime:J

.field final synthetic this$0:Lcom/apple/android/music/figarometrics/events/PageRenderEvent;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V
    .locals 2

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/figarometrics/events/PageRenderEvent$BlockingData;->this$0:Lcom/apple/android/music/figarometrics/events/PageRenderEvent;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const-wide/16 v0, -0x1

    .line 7
    .line 8
    iput-wide v0, p0, Lcom/apple/android/music/figarometrics/events/PageRenderEvent$BlockingData;->requestStartTime:J

    .line 9
    .line 10
    iput-wide v0, p0, Lcom/apple/android/music/figarometrics/events/PageRenderEvent$BlockingData;->responseStartTime:J

    .line 11
    .line 12
    iput-wide v0, p0, Lcom/apple/android/music/figarometrics/events/PageRenderEvent$BlockingData;->responseEndTime:J

    .line 13
    .line 14
    iput-wide v0, p0, Lcom/apple/android/music/figarometrics/events/PageRenderEvent$BlockingData;->parseStartTime:J

    .line 15
    .line 16
    iput-wide v0, p0, Lcom/apple/android/music/figarometrics/events/PageRenderEvent$BlockingData;->parseEndTime:J

    .line 17
    .line 18
    return-void
.end method
