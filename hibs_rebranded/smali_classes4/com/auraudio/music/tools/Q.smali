.class public final synthetic Lcom/auraudio/music/tools/Q;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroid/content/Context;

.field public final synthetic b:Ljava/lang/StringBuilder;


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;Ljava/lang/StringBuilder;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/tools/Q;->a:Landroid/content/Context;

    iput-object p2, p0, Lcom/auraudio/music/tools/Q;->b:Ljava/lang/StringBuilder;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/Q;->a:Landroid/content/Context;

    iget-object v1, p0, Lcom/auraudio/music/tools/Q;->b:Ljava/lang/StringBuilder;

    invoke-static {v0, v1}, Lcom/auraudio/music/tools/AudioOptionTool;->z(Landroid/content/Context;Ljava/lang/StringBuilder;)V

    return-void
.end method
