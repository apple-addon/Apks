.class public final synthetic Lcom/auraudio/music/media/dlna/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/media/dlna/DlnaManager;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/media/dlna/DlnaManager;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/media/dlna/a;->a:Lcom/auraudio/music/media/dlna/DlnaManager;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/media/dlna/a;->a:Lcom/auraudio/music/media/dlna/DlnaManager;

    invoke-static {v0}, Lcom/auraudio/music/media/dlna/DlnaManager;->b(Lcom/auraudio/music/media/dlna/DlnaManager;)V

    return-void
.end method
