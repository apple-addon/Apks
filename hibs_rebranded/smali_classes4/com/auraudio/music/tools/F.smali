.class public final synthetic Lcom/auraudio/music/tools/F;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Landroid/content/Context;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/tools/F;->a:Ljava/lang/String;

    iput-object p2, p0, Lcom/auraudio/music/tools/F;->b:Landroid/content/Context;

    iput-object p3, p0, Lcom/auraudio/music/tools/F;->c:Ljava/lang/String;

    iput-object p4, p0, Lcom/auraudio/music/tools/F;->d:Ljava/lang/String;

    iput-object p5, p0, Lcom/auraudio/music/tools/F;->e:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/F;->a:Ljava/lang/String;

    iget-object v1, p0, Lcom/auraudio/music/tools/F;->b:Landroid/content/Context;

    iget-object v2, p0, Lcom/auraudio/music/tools/F;->c:Ljava/lang/String;

    iget-object v3, p0, Lcom/auraudio/music/tools/F;->d:Ljava/lang/String;

    iget-object v4, p0, Lcom/auraudio/music/tools/F;->e:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    invoke-static {v0, v1, v2, v3, v4}, Lcom/auraudio/music/tools/AudioOptionTool;->b(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)V

    return-void
.end method
