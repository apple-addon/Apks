.class public final synthetic Lcom/auraudio/music/tools/j0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack;

.field public final synthetic b:I

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/tools/j0;->a:Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack;

    iput p2, p0, Lcom/auraudio/music/tools/j0;->b:I

    iput p3, p0, Lcom/auraudio/music/tools/j0;->c:I

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/j0;->a:Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack;

    iget v1, p0, Lcom/auraudio/music/tools/j0;->b:I

    iget v2, p0, Lcom/auraudio/music/tools/j0;->c:I

    invoke-static {v0, v1, v2}, Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack;->a(Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack;II)V

    return-void
.end method
