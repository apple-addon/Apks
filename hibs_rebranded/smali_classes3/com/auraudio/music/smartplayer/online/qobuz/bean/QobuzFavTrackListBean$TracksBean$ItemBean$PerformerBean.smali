.class public Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$PerformerBean;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "PerformerBean"
.end annotation


# instance fields
.field private id:J

.field private name:Ljava/lang/String;

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$PerformerBean;->this$0:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public getId()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$PerformerBean;->id:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$PerformerBean;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public setId(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$PerformerBean;->id:J

    .line 2
    .line 3
    return-void
.end method

.method public setName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$PerformerBean;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
