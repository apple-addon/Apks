.class public final synthetic Lcom/auraudio/music/widget/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/widget/m;

.field public final synthetic b:Lcom/hiby/music/sdk/MediaInfo;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/widget/m;Lcom/hiby/music/sdk/MediaInfo;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/widget/f;->a:Lcom/auraudio/music/widget/m;

    iput-object p2, p0, Lcom/auraudio/music/widget/f;->b:Lcom/hiby/music/sdk/MediaInfo;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/widget/f;->a:Lcom/auraudio/music/widget/m;

    iget-object v1, p0, Lcom/auraudio/music/widget/f;->b:Lcom/hiby/music/sdk/MediaInfo;

    invoke-static {v0, v1}, Lcom/auraudio/music/widget/m;->j(Lcom/auraudio/music/widget/m;Lcom/hiby/music/sdk/MediaInfo;)V

    return-void
.end method
