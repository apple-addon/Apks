.class public final synthetic LE5/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LE5/o;

.field public final synthetic b:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

.field public final synthetic c:Landroid/content/Context;

.field public final synthetic d:LE5/o$b;


# direct methods
.method public synthetic constructor <init>(LE5/o;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Landroid/content/Context;LE5/o$b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LE5/i;->a:LE5/o;

    .line 5
    .line 6
    iput-object p2, p0, LE5/i;->b:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 7
    .line 8
    iput-object p3, p0, LE5/i;->c:Landroid/content/Context;

    .line 9
    .line 10
    iput-object p4, p0, LE5/i;->d:LE5/o$b;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, LE5/i;->a:LE5/o;

    .line 2
    .line 3
    iget-object v1, p0, LE5/i;->b:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 4
    .line 5
    iget-object v2, p0, LE5/i;->c:Landroid/content/Context;

    .line 6
    .line 7
    iget-object v3, p0, LE5/i;->d:LE5/o$b;

    .line 8
    .line 9
    invoke-static {v0, v1, v2, v3}, LE5/o;->a(LE5/o;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Landroid/content/Context;LE5/o$b;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
