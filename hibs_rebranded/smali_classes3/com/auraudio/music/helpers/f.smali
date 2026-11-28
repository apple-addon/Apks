.class public final synthetic Lcom/auraudio/music/helpers/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/MessageQueue$IdleHandler;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/helpers/AdvanceLoadTool;

.field public final synthetic b:Landroid/content/Context;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/helpers/AdvanceLoadTool;Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/helpers/f;->a:Lcom/auraudio/music/helpers/AdvanceLoadTool;

    iput-object p2, p0, Lcom/auraudio/music/helpers/f;->b:Landroid/content/Context;

    return-void
.end method


# virtual methods
.method public final queueIdle()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/f;->a:Lcom/auraudio/music/helpers/AdvanceLoadTool;

    iget-object v1, p0, Lcom/auraudio/music/helpers/f;->b:Landroid/content/Context;

    invoke-static {v0, v1}, Lcom/auraudio/music/helpers/AdvanceLoadTool;->a(Lcom/auraudio/music/helpers/AdvanceLoadTool;Landroid/content/Context;)Z

    move-result v0

    return v0
.end method
