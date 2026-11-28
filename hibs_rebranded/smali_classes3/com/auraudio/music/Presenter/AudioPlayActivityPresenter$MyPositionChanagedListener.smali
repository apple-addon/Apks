.class Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$MyPositionChanagedListener;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/hiby/music/sdk/SmartAv$SmartAvPositionChangedListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "MyPositionChanagedListener"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$MyPositionChanagedListener;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onPositionChanged(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$MyPositionChanagedListener;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->access$1800(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
