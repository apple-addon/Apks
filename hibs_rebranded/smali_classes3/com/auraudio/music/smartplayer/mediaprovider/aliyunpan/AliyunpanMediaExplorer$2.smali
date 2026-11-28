.class Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanMediaExplorer$2;
.super Lcom/auraudio/music/smartplayer/medialist/MediaListOnChangeListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanMediaExplorer;->play(I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanMediaExplorer;

.field final synthetic val$position:I


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanMediaExplorer;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanMediaExplorer$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanMediaExplorer;

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanMediaExplorer$2;->val$position:I

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/medialist/MediaListOnChangeListener;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onChanged(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;",
            ">(",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanMediaExplorer$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanMediaExplorer;

    .line 5
    .line 6
    iget v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanMediaExplorer$2;->val$position:I

    .line 7
    .line 8
    invoke-static {v0, p1, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanMediaExplorer;->access$000(Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanMediaExplorer;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1, p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->removeOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
