.class public final synthetic Lcom/auraudio/music/dingfang/l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/smartplayer/user/Callback;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/smartplayer/user/Callback;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/dingfang/l;->a:Lcom/auraudio/music/smartplayer/user/Callback;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/l;->a:Lcom/auraudio/music/smartplayer/user/Callback;

    invoke-static {v0, p1}, Lcom/auraudio/music/dingfang/DingFanTipsManager;->b(Lcom/auraudio/music/smartplayer/user/Callback;Landroid/view/View;)V

    return-void
.end method
