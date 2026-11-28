.class public final synthetic Lcom/auraudio/music/tools/d0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/hiby/music/smartlink/source/ActionMsg;

.field public final synthetic b:Landroid/content/Context;


# direct methods
.method public synthetic constructor <init>(Lcom/hiby/music/smartlink/source/ActionMsg;Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/tools/d0;->a:Lcom/hiby/music/smartlink/source/ActionMsg;

    iput-object p2, p0, Lcom/auraudio/music/tools/d0;->b:Landroid/content/Context;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/d0;->a:Lcom/hiby/music/smartlink/source/ActionMsg;

    iget-object v1, p0, Lcom/auraudio/music/tools/d0;->b:Landroid/content/Context;

    invoke-static {v0, v1}, Lcom/auraudio/music/tools/AudioOptionTool$13;->a(Lcom/hiby/music/smartlink/source/ActionMsg;Landroid/content/Context;)V

    return-void
.end method
