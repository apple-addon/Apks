.class public Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelPlayListActivity$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelPlayListActivity$e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelPlayListActivity;->initView()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelPlayListActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelPlayListActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelPlayListActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelPlayListActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;)V
    .locals 3

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelPlayListActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelPlayListActivity;

    .line 4
    .line 5
    const-class v2, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getId()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    const-string v2, "id"

    .line 15
    .line 16
    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 17
    .line 18
    .line 19
    const-string v1, "icon"

    .line 20
    .line 21
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getIcon()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelPlayListActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelPlayListActivity;

    .line 29
    .line 30
    invoke-virtual {p1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method
