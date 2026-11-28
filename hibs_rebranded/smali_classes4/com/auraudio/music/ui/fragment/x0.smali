.class public final synthetic Lcom/auraudio/music/ui/fragment/x0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/E0$a;

.field public final synthetic b:Lcom/auraudio/music/smartplayer/medialist/MediaList;

.field public final synthetic c:I

.field public final synthetic d:I

.field public final synthetic e:I


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/ui/fragment/E0$a;Lcom/auraudio/music/smartplayer/medialist/MediaList;III)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/x0;->a:Lcom/auraudio/music/ui/fragment/E0$a;

    iput-object p2, p0, Lcom/auraudio/music/ui/fragment/x0;->b:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    iput p3, p0, Lcom/auraudio/music/ui/fragment/x0;->c:I

    iput p4, p0, Lcom/auraudio/music/ui/fragment/x0;->d:I

    iput p5, p0, Lcom/auraudio/music/ui/fragment/x0;->e:I

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/x0;->a:Lcom/auraudio/music/ui/fragment/E0$a;

    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/x0;->b:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    iget v2, p0, Lcom/auraudio/music/ui/fragment/x0;->c:I

    iget v3, p0, Lcom/auraudio/music/ui/fragment/x0;->d:I

    iget v4, p0, Lcom/auraudio/music/ui/fragment/x0;->e:I

    invoke-static {v0, v1, v2, v3, v4}, Lcom/auraudio/music/ui/fragment/E0$a;->g(Lcom/auraudio/music/ui/fragment/E0$a;Lcom/auraudio/music/smartplayer/medialist/MediaList;III)V

    return-void
.end method
