.class Lcom/auraudio/music/Presenter/AllSongFragmentPresenter$AudioOptionListener$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/AllSongFragmentPresenter$AudioOptionListener;->updateNum(I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/Presenter/AllSongFragmentPresenter$AudioOptionListener;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/AllSongFragmentPresenter$AudioOptionListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter$AudioOptionListener$1;->this$1:Lcom/auraudio/music/Presenter/AllSongFragmentPresenter$AudioOptionListener;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter$AudioOptionListener$1;->this$1:Lcom/auraudio/music/Presenter/AllSongFragmentPresenter$AudioOptionListener;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter$AudioOptionListener;->this$0:Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/Presenter/AllSongFragmentPresenter;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Lcom/auraudio/music/tools/BatchModeTool;->cancelSelect()V

    .line 10
    .line 11
    .line 12
    return-void
.end method
