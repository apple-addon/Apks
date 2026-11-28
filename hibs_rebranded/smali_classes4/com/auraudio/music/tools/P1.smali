.class public final synthetic Lcom/auraudio/music/tools/P1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/tools/ScanMusicDialogTool;

.field public final synthetic b:Z


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/tools/ScanMusicDialogTool;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/tools/P1;->a:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    iput-boolean p2, p0, Lcom/auraudio/music/tools/P1;->b:Z

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/P1;->a:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    iget-boolean v1, p0, Lcom/auraudio/music/tools/P1;->b:Z

    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->p(Lcom/auraudio/music/tools/ScanMusicDialogTool;Z)V

    return-void
.end method
