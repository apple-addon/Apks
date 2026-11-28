.class public Lr5/z$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lr5/z;->a0(Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/smartplayer/medialist/MediaList;

.field public final synthetic b:Ljava/util/List;

.field public final synthetic c:Lr5/z;


# direct methods
.method public constructor <init>(Lr5/z;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lr5/z$c;->c:Lr5/z;

    .line 2
    .line 3
    iput-object p2, p0, Lr5/z$c;->a:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 4
    .line 5
    iput-object p3, p0, Lr5/z$c;->b:Ljava/util/List;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lr5/z$c;->c:Lr5/z;

    .line 2
    .line 3
    iget-object v1, p0, Lr5/z$c;->a:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 4
    .line 5
    iget-object v2, p0, Lr5/z$c;->b:Ljava/util/List;

    .line 6
    .line 7
    invoke-virtual {v0, v1, v2}, Lr5/z;->J(Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;)Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-static {v0, v1}, Lr5/z;->A(Lr5/z;Ljava/util/List;)Ljava/util/List;

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lr5/z$c;->c:Lr5/z;

    .line 15
    .line 16
    invoke-static {v0}, Lr5/z;->v(Lr5/z;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    iget-object v0, p0, Lr5/z$c;->c:Lr5/z;

    .line 23
    .line 24
    invoke-static {v0}, Lr5/z;->g(Lr5/z;)Landroid/os/Handler;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    const/4 v1, 0x6

    .line 29
    invoke-virtual {v0, v1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 30
    .line 31
    .line 32
    :cond_0
    return-void
.end method
