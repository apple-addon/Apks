.class public Lcom/auraudio/music/plugin/atrender/NewSaRender$c;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/plugin/atrender/NewSaRender;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "c"
.end annotation


# instance fields
.field public a:Landroid/media/AudioTrack;

.field public final synthetic b:Lcom/auraudio/music/plugin/atrender/NewSaRender;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/plugin/atrender/NewSaRender;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$c;->b:Lcom/auraudio/music/plugin/atrender/NewSaRender;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a()Landroid/media/AudioTrack;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$c;->a:Landroid/media/AudioTrack;

    .line 2
    .line 3
    return-object v0
.end method

.method public b()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/plugin/atrender/NewSaRender;->i()Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "AudioTrackHolder reset."

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$c;->a:Landroid/media/AudioTrack;

    .line 11
    .line 12
    invoke-virtual {v0}, Landroid/media/AudioTrack;->release()V

    .line 13
    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    iput-object v0, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$c;->a:Landroid/media/AudioTrack;

    .line 17
    .line 18
    return-void
.end method

.method public c(Landroid/media/AudioTrack;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$c;->a:Landroid/media/AudioTrack;

    .line 2
    .line 3
    return-void
.end method
