.class public Lcom/auraudio/music/broadcast/RemoveFileBroadcast$a;
.super Landroid/os/Handler;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/broadcast/RemoveFileBroadcast;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/broadcast/RemoveFileBroadcast;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/broadcast/RemoveFileBroadcast;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast$a;->a:Lcom/auraudio/music/broadcast/RemoveFileBroadcast;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/os/Handler;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public handleMessage(Landroid/os/Message;)V
    .locals 2

    .line 1
    iget v0, p1, Landroid/os/Message;->what:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    if-eq v0, v1, :cond_0

    .line 5
    .line 6
    const/4 v1, 0x3

    .line 7
    if-eq v0, v1, :cond_1

    .line 8
    .line 9
    const/4 v1, 0x4

    .line 10
    if-eq v0, v1, :cond_2

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast$a;->a:Lcom/auraudio/music/broadcast/RemoveFileBroadcast;

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->l()V

    .line 16
    .line 17
    .line 18
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast$a;->a:Lcom/auraudio/music/broadcast/RemoveFileBroadcast;

    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->d()V

    .line 21
    .line 22
    .line 23
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/broadcast/RemoveFileBroadcast$a;->a:Lcom/auraudio/music/broadcast/RemoveFileBroadcast;

    .line 24
    .line 25
    invoke-virtual {v0}, Lcom/auraudio/music/broadcast/RemoveFileBroadcast;->c()V

    .line 26
    .line 27
    .line 28
    :goto_0
    invoke-super {p0, p1}, Landroid/os/Handler;->handleMessage(Landroid/os/Message;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method
