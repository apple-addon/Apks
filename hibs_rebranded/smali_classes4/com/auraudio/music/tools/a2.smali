.class public final synthetic Lcom/auraudio/music/tools/a2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/tools/ScanMusicDialogTool$3;

.field public final synthetic b:Z

.field public final synthetic c:Z

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:I

.field public final synthetic f:I

.field public final synthetic g:I


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/tools/ScanMusicDialogTool$3;ZZLjava/lang/String;III)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/tools/a2;->a:Lcom/auraudio/music/tools/ScanMusicDialogTool$3;

    iput-boolean p2, p0, Lcom/auraudio/music/tools/a2;->b:Z

    iput-boolean p3, p0, Lcom/auraudio/music/tools/a2;->c:Z

    iput-object p4, p0, Lcom/auraudio/music/tools/a2;->d:Ljava/lang/String;

    iput p5, p0, Lcom/auraudio/music/tools/a2;->e:I

    iput p6, p0, Lcom/auraudio/music/tools/a2;->f:I

    iput p7, p0, Lcom/auraudio/music/tools/a2;->g:I

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/a2;->a:Lcom/auraudio/music/tools/ScanMusicDialogTool$3;

    iget-boolean v1, p0, Lcom/auraudio/music/tools/a2;->b:Z

    iget-boolean v2, p0, Lcom/auraudio/music/tools/a2;->c:Z

    iget-object v3, p0, Lcom/auraudio/music/tools/a2;->d:Ljava/lang/String;

    iget v4, p0, Lcom/auraudio/music/tools/a2;->e:I

    iget v5, p0, Lcom/auraudio/music/tools/a2;->f:I

    iget v6, p0, Lcom/auraudio/music/tools/a2;->g:I

    invoke-static/range {v0 .. v6}, Lcom/auraudio/music/tools/ScanMusicDialogTool$3;->a(Lcom/auraudio/music/tools/ScanMusicDialogTool$3;ZZLjava/lang/String;III)V

    return-void
.end method
