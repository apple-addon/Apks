.class public final synthetic LE5/p;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LE5/o$b;


# instance fields
.field public final synthetic a:LE5/o$e;

.field public final synthetic b:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;


# direct methods
.method public synthetic constructor <init>(LE5/o$e;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LE5/p;->a:LE5/o$e;

    .line 5
    .line 6
    iput-object p2, p0, LE5/p;->b:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Landroid/graphics/Bitmap;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE5/p;->a:LE5/o$e;

    .line 2
    .line 3
    iget-object v1, p0, LE5/p;->b:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 4
    .line 5
    invoke-static {v0, v1, p1, p2}, LE5/o$e;->b(LE5/o$e;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Landroid/graphics/Bitmap;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
