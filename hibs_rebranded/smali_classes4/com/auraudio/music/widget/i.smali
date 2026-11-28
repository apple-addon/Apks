.class public final synthetic Lcom/auraudio/music/widget/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/widget/m;

.field public final synthetic b:J

.field public final synthetic c:Lcom/auraudio/music/smartplayer/xmodule/Xid;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Landroid/widget/ImageView;

.field public final synthetic g:Lcom/auraudio/music/smartplayer/model/ItemModel;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/widget/m;JLcom/auraudio/music/smartplayer/xmodule/Xid;Ljava/lang/String;Ljava/lang/String;Landroid/widget/ImageView;Lcom/auraudio/music/smartplayer/model/ItemModel;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/widget/i;->a:Lcom/auraudio/music/widget/m;

    iput-wide p2, p0, Lcom/auraudio/music/widget/i;->b:J

    iput-object p4, p0, Lcom/auraudio/music/widget/i;->c:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    iput-object p5, p0, Lcom/auraudio/music/widget/i;->d:Ljava/lang/String;

    iput-object p6, p0, Lcom/auraudio/music/widget/i;->e:Ljava/lang/String;

    iput-object p7, p0, Lcom/auraudio/music/widget/i;->f:Landroid/widget/ImageView;

    iput-object p8, p0, Lcom/auraudio/music/widget/i;->g:Lcom/auraudio/music/smartplayer/model/ItemModel;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/widget/i;->a:Lcom/auraudio/music/widget/m;

    iget-wide v1, p0, Lcom/auraudio/music/widget/i;->b:J

    iget-object v3, p0, Lcom/auraudio/music/widget/i;->c:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    iget-object v4, p0, Lcom/auraudio/music/widget/i;->d:Ljava/lang/String;

    iget-object v5, p0, Lcom/auraudio/music/widget/i;->e:Ljava/lang/String;

    iget-object v6, p0, Lcom/auraudio/music/widget/i;->f:Landroid/widget/ImageView;

    iget-object v7, p0, Lcom/auraudio/music/widget/i;->g:Lcom/auraudio/music/smartplayer/model/ItemModel;

    invoke-static/range {v0 .. v7}, Lcom/auraudio/music/widget/m;->e(Lcom/auraudio/music/widget/m;JLcom/auraudio/music/smartplayer/xmodule/Xid;Ljava/lang/String;Ljava/lang/String;Landroid/widget/ImageView;Lcom/auraudio/music/smartplayer/model/ItemModel;)V

    return-void
.end method
