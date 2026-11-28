.class public final synthetic Lcom/auraudio/music/tools/M;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LP6/n$e;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

.field public final synthetic c:Landroid/app/Activity;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Landroid/app/Activity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/tools/M;->a:Ljava/lang/String;

    iput-object p2, p0, Lcom/auraudio/music/tools/M;->b:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    iput-object p3, p0, Lcom/auraudio/music/tools/M;->c:Landroid/app/Activity;

    return-void
.end method


# virtual methods
.method public final a(LP6/n$d;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/M;->a:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/tools/M;->b:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/auraudio/music/tools/M;->c:Landroid/app/Activity;

    .line 6
    .line 7
    invoke-static {v0, v1, v2, p1}, Lcom/auraudio/music/tools/AudioOptionTool;->y(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Landroid/app/Activity;LP6/n$d;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
