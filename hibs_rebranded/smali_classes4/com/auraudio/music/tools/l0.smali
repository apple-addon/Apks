.class public final synthetic Lcom/auraudio/music/tools/l0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/MessageQueue$IdleHandler;


# instance fields
.field public final synthetic a:Landroid/renderscript/RenderScript;


# direct methods
.method public synthetic constructor <init>(Landroid/renderscript/RenderScript;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/tools/l0;->a:Landroid/renderscript/RenderScript;

    return-void
.end method


# virtual methods
.method public final queueIdle()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/l0;->a:Landroid/renderscript/RenderScript;

    invoke-static {v0}, Lcom/auraudio/music/tools/BitmapTool;->a(Landroid/renderscript/RenderScript;)Z

    move-result v0

    return v0
.end method
