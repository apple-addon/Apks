.class public final synthetic Lcom/auraudio/music/widget/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/widget/m;

.field public final synthetic b:Lcom/auraudio/music/smartplayer/xmodule/Xid;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Lcom/auraudio/music/smartplayer/model/ItemModel;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/widget/m;Lcom/auraudio/music/smartplayer/xmodule/Xid;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/model/ItemModel;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/widget/h;->a:Lcom/auraudio/music/widget/m;

    iput-object p2, p0, Lcom/auraudio/music/widget/h;->b:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    iput-object p3, p0, Lcom/auraudio/music/widget/h;->c:Ljava/lang/String;

    iput-object p4, p0, Lcom/auraudio/music/widget/h;->d:Ljava/lang/String;

    iput-object p5, p0, Lcom/auraudio/music/widget/h;->e:Lcom/auraudio/music/smartplayer/model/ItemModel;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/widget/h;->a:Lcom/auraudio/music/widget/m;

    iget-object v1, p0, Lcom/auraudio/music/widget/h;->b:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    iget-object v2, p0, Lcom/auraudio/music/widget/h;->c:Ljava/lang/String;

    iget-object v3, p0, Lcom/auraudio/music/widget/h;->d:Ljava/lang/String;

    iget-object v4, p0, Lcom/auraudio/music/widget/h;->e:Lcom/auraudio/music/smartplayer/model/ItemModel;

    invoke-static {v0, v1, v2, v3, v4}, Lcom/auraudio/music/widget/m;->h(Lcom/auraudio/music/widget/m;Lcom/auraudio/music/smartplayer/xmodule/Xid;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/model/ItemModel;)V

    return-void
.end method
