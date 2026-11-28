.class Lcom/auraudio/music/Presenter/SonglistFragmentPresenter$10;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/Handler$Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter$10;->this$0:Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public handleMessage(Landroid/os/Message;)Z
    .locals 1

    .line 1
    iget p1, p1, Landroid/os/Message;->what:I

    .line 2
    .line 3
    const/4 v0, 0x2

    .line 4
    if-ne p1, v0, :cond_0

    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter$10;->this$0:Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;

    .line 7
    .line 8
    invoke-static {p1}, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->access$700(Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;)V

    .line 9
    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x1

    .line 13
    if-ne p1, v0, :cond_1

    .line 14
    .line 15
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter$10;->this$0:Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;

    .line 16
    .line 17
    invoke-static {p1}, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->access$900(Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;)V

    .line 18
    .line 19
    .line 20
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter$10;->this$0:Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;

    .line 21
    .line 22
    invoke-static {p1}, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->access$1000(Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;)Landroid/app/Dialog;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    if-eqz p1, :cond_1

    .line 27
    .line 28
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter$10;->this$0:Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;

    .line 29
    .line 30
    invoke-static {p1}, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->access$1000(Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;)Landroid/app/Dialog;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    .line 35
    .line 36
    .line 37
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 38
    return p1
.end method
