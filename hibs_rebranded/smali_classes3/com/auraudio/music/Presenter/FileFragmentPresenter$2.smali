.class Lcom/auraudio/music/Presenter/FileFragmentPresenter$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lt5/w$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/FileFragmentPresenter;->updateDatas()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/FileFragmentPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/FileFragmentPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/FileFragmentPresenter$2;->this$0:Lcom/auraudio/music/Presenter/FileFragmentPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public dirPathCallback(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/FileFragmentPresenter$2;->this$0:Lcom/auraudio/music/Presenter/FileFragmentPresenter;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Presenter/FileFragmentPresenter;->mView:Lt5/x$a;

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lt5/x$a;->G0(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
