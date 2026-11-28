.class public Lcom/auraudio/music/Activity/AudioPlayTVActivity$b;
.super Landroid/os/Handler;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/AudioPlayTVActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/AudioPlayTVActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/AudioPlayTVActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity$b;->a:Lcom/auraudio/music/Activity/AudioPlayTVActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/os/Handler;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public handleMessage(Landroid/os/Message;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/os/Message;->getData()Landroid/os/Bundle;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-string v0, "position"

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const-string v1, "duration"

    .line 12
    .line 13
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    iget-object v1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity$b;->a:Lcom/auraudio/music/Activity/AudioPlayTVActivity;

    .line 18
    .line 19
    invoke-static {v1}, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->x3(Lcom/auraudio/music/Activity/AudioPlayTVActivity;)Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-nez v1, :cond_0

    .line 24
    .line 25
    iget-object v1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity$b;->a:Lcom/auraudio/music/Activity/AudioPlayTVActivity;

    .line 26
    .line 27
    invoke-static {v1, v0, p1}, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->z3(Lcom/auraudio/music/Activity/AudioPlayTVActivity;II)V

    .line 28
    .line 29
    .line 30
    :cond_0
    return-void
.end method
