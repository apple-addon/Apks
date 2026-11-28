.class public final synthetic Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/hiby/music/sdk/MediaPlayer$IGetUri;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/a;->a:Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager;

    return-void
.end method


# virtual methods
.method public final getUri(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/a;->a:Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager;

    invoke-static {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager;->a(Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method
