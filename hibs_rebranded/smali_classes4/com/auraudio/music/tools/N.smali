.class public final synthetic Lcom/auraudio/music/tools/N;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/dingfang/libdownload/Downloader$IUrlPathCompare;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/smartplayer/event/ComeFrom;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/smartplayer/event/ComeFrom;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/tools/N;->a:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    return-void
.end method


# virtual methods
.method public final isSamePth(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/N;->a:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    invoke-static {v0, p1, p2}, Lcom/auraudio/music/tools/AudioOptionTool;->j(Lcom/auraudio/music/smartplayer/event/ComeFrom;Ljava/lang/String;Ljava/lang/String;)Z

    move-result p1

    return p1
.end method
