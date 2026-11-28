.class public final synthetic Lcom/auraudio/music/Activity/p2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/tools/BatchModeTool$OnBatchModeChangedListener;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Main3Activity;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Activity/Main3Activity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Activity/p2;->a:Lcom/auraudio/music/Activity/Main3Activity;

    return-void
.end method


# virtual methods
.method public final onBatchModeChanged(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/p2;->a:Lcom/auraudio/music/Activity/Main3Activity;

    invoke-static {v0, p1}, Lcom/auraudio/music/Activity/Main3Activity;->A3(Lcom/auraudio/music/Activity/Main3Activity;Z)V

    return-void
.end method
