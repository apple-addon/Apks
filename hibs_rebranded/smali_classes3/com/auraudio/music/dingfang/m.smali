.class public final synthetic Lcom/auraudio/music/dingfang/m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/smartplayer/user/Callback;

.field public final synthetic b:Z


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/smartplayer/user/Callback;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/dingfang/m;->a:Lcom/auraudio/music/smartplayer/user/Callback;

    iput-boolean p2, p0, Lcom/auraudio/music/dingfang/m;->b:Z

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/m;->a:Lcom/auraudio/music/smartplayer/user/Callback;

    iget-boolean v1, p0, Lcom/auraudio/music/dingfang/m;->b:Z

    invoke-static {v0, v1, p1}, Lcom/auraudio/music/dingfang/DingFanTipsManager;->a(Lcom/auraudio/music/smartplayer/user/Callback;ZLandroid/view/View;)V

    return-void
.end method
