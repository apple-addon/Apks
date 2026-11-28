.class Lcom/auraudio/music/Presenter/LocalFragmentPresenter$UpdateDatasRunnable;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Presenter/LocalFragmentPresenter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "UpdateDatasRunnable"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/LocalFragmentPresenter;

.field updateDatasCallback:Lt5/C$b;


# direct methods
.method private constructor <init>(Lcom/auraudio/music/Presenter/LocalFragmentPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$UpdateDatasRunnable;->this$0:Lcom/auraudio/music/Presenter/LocalFragmentPresenter;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/auraudio/music/Presenter/LocalFragmentPresenter;Lcom/auraudio/music/Presenter/LocalFragmentPresenter$1;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$UpdateDatasRunnable;-><init>(Lcom/auraudio/music/Presenter/LocalFragmentPresenter;)V

    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/Presenter/LocalFragmentPresenter$UpdateDatasRunnable;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$UpdateDatasRunnable;->lambda$run$0()V

    return-void
.end method

.method private synthetic lambda$run$0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$UpdateDatasRunnable;->this$0:Lcom/auraudio/music/Presenter/LocalFragmentPresenter;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$UpdateDatasRunnable;->updateDatasCallback:Lt5/C$b;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->access$700(Lcom/auraudio/music/Presenter/LocalFragmentPresenter;Lt5/C$b;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/Thread;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/Presenter/U1;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/U1;-><init>(Lcom/auraudio/music/Presenter/LocalFragmentPresenter$UpdateDatasRunnable;)V

    .line 6
    .line 7
    .line 8
    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    const-string v1, "updateDatasImpl"

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/Thread;->setName(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 17
    .line 18
    .line 19
    return-void
.end method
